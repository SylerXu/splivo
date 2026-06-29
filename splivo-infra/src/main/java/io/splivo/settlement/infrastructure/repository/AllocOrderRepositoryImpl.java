package io.splivo.settlement.infrastructure.repository;

import java.util.List;
import java.util.Map;

import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.google.common.collect.Lists;
import io.splivo.settlement.common.exception.BizException;
import io.splivo.settlement.common.exception.error.AllocFlowErrorCodeEnum;
import io.splivo.settlement.domain.alloc.repository.AllocOrderRepository;
import io.splivo.settlement.domain.alloc.value.AllocOrder;
import io.splivo.settlement.domain.alloc.value.AllocOrderItem;
import io.splivo.settlement.infrastructure.entity.AllocOrderItemPO;
import io.splivo.settlement.infrastructure.entity.AllocOrderPO;
import io.splivo.settlement.infrastructure.mapper.convert.AllocOrderDomainConverter;
import io.splivo.settlement.infrastructure.mapper.logic.command.AllocOrderItemLogicCommandMapper;
import io.splivo.settlement.infrastructure.mapper.logic.command.AllocOrderLogicCommandMapper;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.collections4.CollectionUtils;
import org.apache.ibatis.session.ExecutorType;
import org.apache.ibatis.session.SqlSession;
import org.apache.ibatis.session.SqlSessionFactory;

import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

/**
 * 分账订单仓库实现（基础设施层）
 * <p>
 * 职责：实现领域接口，使用MyBatis进行数据访问
 * </p>
 *
 * @author Cyborg
 * @since 2025/11/14
 */
@Slf4j
@Repository
@RequiredArgsConstructor
public class AllocOrderRepositoryImpl implements AllocOrderRepository {

    /**
     * 分账明细保存并发处理阈值：明细数量超过此值时使用MyBatis Batch模式分片插入
     * 小于等于此值时使用直接批量插入，避免Batch模式的开销
     */
    private static final int SAVE_ALLOC_ORDER_ITEM_BATCH_THRESHOLD = 1000;

    /**
     * 分账明细保存批量大小：使用Batch模式时，每批插入的数量
     */
    private static final int SAVE_ALLOC_ORDER_ITEM_BATCH_SIZE = 500;

    private static final boolean DISABLE_AUTO_COMMIT = false;

    private final AllocOrderLogicCommandMapper orderMapper;

    private final AllocOrderItemLogicCommandMapper itemMapper;

    private final SqlSessionFactory sqlSessionFactory;


    public void saveAll(List<AllocOrderPO> orders) {
        if (CollectionUtils.isEmpty(orders)) {
            return;
        }

        try {
            orderMapper.insertBatch(orders);
        }
        catch (Exception e) {
            log.error("保存分账订单失败 | 数量={}", orders.size(), e);
            throw new BizException(AllocFlowErrorCodeEnum.ALLOC_ORDER_SAVE_FAILED);
        }
    }


    public void saveAllItems(List<AllocOrderItemPO> items) {
        if (CollectionUtils.isEmpty(items)) {
            return;
        }

        // 根据数量决定保存策略
        if (items.size() > SAVE_ALLOC_ORDER_ITEM_BATCH_THRESHOLD) {
            // 超过阈值：使用MyBatis Batch模式分片插入（单线程）
            saveAllItemsWithBatchMode(items);
        }
        else {
            // 不超过阈值：直接批量插入
            saveAllItemsDirect(items);
        }
    }


    /**
     * 直接批量插入（小量数据）
     */
    private void saveAllItemsDirect(List<AllocOrderItemPO> items) {
        try {
            itemMapper.insertBatch(items);
        }
        catch (Exception e) {
            log.error("保存分账明细失败 | 数量={}", items.size(), e);
            throw new BizException(AllocFlowErrorCodeEnum.ALLOC_ORDER_ITEM_SAVE_FAILED);
        }
    }

    /**
     * 使用MyBatis Batch模式分片插入（单线程执行）
     * <p>
     * 超过阈值时使用Batch模式，分片插入，提升大量数据的插入性能
     * </p>
     */
    private void saveAllItemsWithBatchMode(List<AllocOrderItemPO> items) {
        try (SqlSession batchSession = sqlSessionFactory.openSession(ExecutorType.BATCH, DISABLE_AUTO_COMMIT)) {
            var batchMapper = batchSession.getMapper(AllocOrderItemLogicCommandMapper.class);

            // Guava 分片，每个分片大小为 SAVE_ALLOC_ORDER_ITEM_BATCH_SIZE
            var partitions = Lists.partition(items, SAVE_ALLOC_ORDER_ITEM_BATCH_SIZE);

            for (var partition : partitions) {
                for (AllocOrderItemPO item : partition) {
                    batchMapper.insert(item);
                }
                // 每个分片 flush 一次，控制 JDBC 批量大小与内存占用
                batchSession.flushStatements();
                batchSession.commit();
                batchSession.clearCache();
            }

            // flush 剩余 SQL 并提交
            batchSession.flushStatements();
            batchSession.commit();
        }
        catch (Exception e) {
            log.error("分账明细Batch模式保存失败 | 数量={}", items.size(), e);
            throw new BizException(AllocFlowErrorCodeEnum.ALLOC_ORDER_ITEM_SAVE_FAILED);
        }
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void saveAllOrdersAndItems(List<AllocOrder> orders, List<AllocOrderItem> items) {
        // 保存分账订单
        saveAll(AllocOrderDomainConverter.INSTANCE.toInfraEntity(orders));

        // 保存分账明细（统一使用单线程保存）
        saveAllItems(AllocOrderDomainConverter.INSTANCE.toInfraEntityItems(items));
    }

    @Override
    public void batchUpdateOutOrderCode(Map<String, String> allocOrderCodeToOutOrderCodeMap) {
        if (allocOrderCodeToOutOrderCodeMap == null || allocOrderCodeToOutOrderCodeMap.isEmpty()) {
            return;
        }

        // 仅服务于本方法的语义载体
        record OutOrderCodeBinding(String allocOrderCode, String outOrderCode) {
        }

        var bindings = allocOrderCodeToOutOrderCodeMap.entrySet()
                .stream()
                .map(e -> new OutOrderCodeBinding(e.getKey(), e.getValue()))
                .toList();

        // 逐个更新每个分账订单的outOrderCode
        for (OutOrderCodeBinding binding : bindings) {

            var outOrderCodeUpdate = new LambdaUpdateWrapper<AllocOrderPO>()
                    .eq(AllocOrderPO::getAllocOrderCode, binding.allocOrderCode())
                    .set(AllocOrderPO::getOutOrderCode, binding.outOrderCode());

            int updated = orderMapper.update(outOrderCodeUpdate);

            if (updated <= 0) {
                log.error("更新 outOrderCode 失败 | {}", binding);
                throw new BizException(AllocFlowErrorCodeEnum.UPDATE_OUT_ORDER_CODE_FAILED);
            }
        }
    }

    @Override
    public void updateOutOrderCode(List<String> allocOrderCodes, String outOrderCode) {
        if (CollectionUtils.isEmpty(allocOrderCodes)) {
            return;
        }

        var updateResult = orderMapper.update(
                new LambdaUpdateWrapper<AllocOrderPO>()
                        .in(AllocOrderPO::getAllocOrderCode, allocOrderCodes)
                        .set(AllocOrderPO::getOutOrderCode, outOrderCode)
        );

        if (updateResult <= 0) {
            log.error("更新outOrderCode失败 | outOrderCode={}, 订单数={}", outOrderCode, allocOrderCodes.size());
            throw new BizException(AllocFlowErrorCodeEnum.UPDATE_OUT_ORDER_CODE_FAILED);
        }
    }
}

