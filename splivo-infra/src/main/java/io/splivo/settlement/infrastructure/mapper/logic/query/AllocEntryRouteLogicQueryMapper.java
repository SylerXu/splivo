package io.splivo.settlement.infrastructure.mapper.logic.query;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import io.splivo.settlement.infrastructure.entity.AllocEntryRoutePO;
import org.apache.ibatis.annotations.Mapper;

/**
 * 分账入口路由查询Mapper接口
 * <p>
 * 遵循CQRS架构，专门用于查询操作（只读）
 * </p>
 *
 * @author Cyborg
 * @since 2026/1/15
 */
@Mapper
public interface AllocEntryRouteLogicQueryMapper extends BaseMapper<AllocEntryRoutePO> {
}