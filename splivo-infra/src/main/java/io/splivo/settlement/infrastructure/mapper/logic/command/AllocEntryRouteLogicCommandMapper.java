package io.splivo.settlement.infrastructure.mapper.logic.command;


import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import io.splivo.settlement.infrastructure.entity.AllocEntryRoutePO;
import org.apache.ibatis.annotations.Mapper;

/**
 * 分账入口路由命令Mapper接口
 * <p>
 * 遵循CQRS架构，专门用于命令操作（增、删、改）
 * </p>
 *
 * @author Cyborg
 * @since 2026/1/15
 */
@Mapper
public interface AllocEntryRouteLogicCommandMapper extends BaseMapper<AllocEntryRoutePO> {
}
