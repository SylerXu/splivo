package io.splivo.settlement.infrastructure.repository;

import java.util.Objects;
import java.util.function.Function;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.github.benmanes.caffeine.cache.Cache;
import io.splivo.settlement.common.util.BizExceptionUtils;
import io.splivo.settlement.domain.alloc.context.AllocEntryRouteContext;
import io.splivo.settlement.domain.alloc.repository.AllocEntryRouteLocalRepository;
import io.splivo.settlement.domain.alloc.value.AllocEntryRouteResult;
import io.splivo.settlement.infrastructure.assembler.AllocEntryRouteInfraAssembler;
import io.splivo.settlement.infrastructure.assembler.convert.AllocEntryRouteInfraConvert;
import io.splivo.settlement.infrastructure.cache.route.AllocEntryRouteCacheDimension;
import io.splivo.settlement.infrastructure.cache.route.AllocEntryRouteCacheKeyGenerator;
import io.splivo.settlement.infrastructure.entity.AllocEntryRoutePO;
import io.splivo.settlement.infrastructure.mapper.logic.query.AllocEntryRouteLogicQueryMapper;
import lombok.extern.slf4j.Slf4j;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Repository;

/**
 * 分账入口路由本地缓存查询仓储实现（基础设施层）
 * <p>
 * 职责：实现领域接口，提供基于Caffeine本地缓存的分账入口路由查询能力
 * <p>
 * 缓存策略：
 * - Key设计：按路由唯一维度缓存 alloc:entry:route:{hash}
 * - Value：单个分账入口路由结果（一对一关系）
 * - 查询失败时自动降级到数据库直查
 *
 * @author Cyborg
 * @since 2026-01-15
 */
@Repository
@Slf4j
public class AllocEntryRouteLocalRepositoryImpl implements AllocEntryRouteLocalRepository {

    private final Cache<String, AllocEntryRouteResult> cache;

    private final AllocEntryRouteLogicQueryMapper mapper;

    public AllocEntryRouteLocalRepositoryImpl(
            @Qualifier("allocEntryRouteCache") Cache<String, AllocEntryRouteResult> cache,
            AllocEntryRouteLogicQueryMapper mapper) {
        this.cache = cache;
        this.mapper = mapper;
    }

    @Override
    public AllocEntryRouteResult findByEntryRouteUniqueKeyWithCache(AllocEntryRouteContext context) {
        // 1. 生成缓存Key（包含路由唯一维度）
        var dimension = AllocEntryRouteInfraAssembler.toCacheDimension(context);
        var cacheKey = AllocEntryRouteCacheKeyGenerator.generateAllocEntryRouteCacheDimensionKey(dimension);

        // 2. 从缓存获取路由（未命中则查询数据库）
        try {
            return cache.get(cacheKey, loadAllocEntryRouteByDimensionOnCacheMiss(dimension));
        }
        catch (Exception e) {
            log.error("查询分账入口路由缓存异常，降级查询数据库 | cacheKey={}, error={}", cacheKey, BizExceptionUtils.formatException(e));
            return findEntryRouteFromDatabase(dimension);
        }
    }

    /**
     * 创建查询路由的函数
     * <p>
     * 用于缓存未命中时的数据库查询，根据维度信息查询路由
     *
     * @param dimension 缓存维度
     * @return 查询路由的函数
     */
    private Function<String, AllocEntryRouteResult> loadAllocEntryRouteByDimensionOnCacheMiss(AllocEntryRouteCacheDimension dimension) {
        return key -> queryEntryRouteFromDatabase(
                dimension.getEntryCode(),
                dimension.getCreatePartnerCode(),
                dimension.getBizType(),
                dimension.getBizCode());
    }

    /**
     * 从数据库查询分账入口路由
     * <p>
     * 查询条件：entryCode + createPartnerCode + bizType + bizCode
     *
     * @param entryCode 用户触达入口编码
     * @param createPartnerCode 规则创建方/平台方编码
     * @param bizType 业务类型
     * @param bizCode 业务子编码
     * @return 分账入口路由结果，如果不存在返回null
     */
    private AllocEntryRouteResult queryEntryRouteFromDatabase(
            String entryCode,
            String createPartnerCode,
            Integer bizType,
            String bizCode) {
        // 构建查询条件
        LambdaQueryWrapper<AllocEntryRoutePO> wrapper = new LambdaQueryWrapper<AllocEntryRoutePO>()
                .eq(AllocEntryRoutePO::getEntryCode, entryCode)
                .eq(AllocEntryRoutePO::getCreatePartnerCode, createPartnerCode)
                .eq(AllocEntryRoutePO::getBizType, bizType)
                .eq(AllocEntryRoutePO::getBizCode, bizCode)
                .last("LIMIT 1");

        // 查询实体
        AllocEntryRoutePO entity = mapper.selectOne(wrapper);

        if (Objects.isNull(entity)) {
            log.debug("从数据库查询分账入口路由 | entryCode={}, createPartnerCode={}, bizType={}, bizCode={}, 查询结果=null",
                    entryCode, createPartnerCode, bizType, bizCode);
            return null;
        }
        else {
            log.debug("从数据库查询分账入口路由 | entryCode={}, createPartnerCode={}, bizType={}, bizCode={}, initiatorPartnerCode={}",
                    entryCode, createPartnerCode, bizType, bizCode, entity.getInitiatorPartnerCode());
            return AllocEntryRouteInfraConvert.INSTANCE.toResult(entity);
        }
    }

    /**
     * 从数据库查询分账入口路由（降级方案）
     * <p>
     * 当缓存查询异常时，直接查询数据库获取路由
     *
     * @param dimension 缓存维度
     * @return 分账入口路由结果，如果不存在返回null
     */
    private AllocEntryRouteResult findEntryRouteFromDatabase(AllocEntryRouteCacheDimension dimension) {
        return queryEntryRouteFromDatabase(
                dimension.getEntryCode(),
                dimension.getCreatePartnerCode(),
                dimension.getBizType(),
                dimension.getBizCode());
    }
}