package io.splivo.settlement.bootstrap.config.mybatis;

import java.time.LocalDateTime;

import com.baomidou.mybatisplus.core.handlers.MetaObjectHandler;
import io.splivo.settlement.common.enums.DeleteFlagEnum;
import io.splivo.settlement.common.enums.EnableFlagEnum;
import io.splivo.settlement.common.exception.CommonCode;
import org.apache.ibatis.reflection.MetaObject;

import org.springframework.stereotype.Component;

/**
 * 基础元对象处理器
 *
 * <p>该类实现了 MetaObjectFill 接口，提供了基础的字段自动填充功能。
 * 在实体对象插入和更新时，自动填充常用的字段值，如创建时间、更新时间、
 * 删除标志、启用标志等。</p>
 *
 * <p>填充的字段包括：</p>
 * <ul>
 *   <li>INPUT_DATE：输入日期（创建时间）</li>
 *   <li>UPDATE_DATE：更新日期（更新时间）</li>
 *   <li>ENABLE_FLAG：启用标志（默认禁用）</li>
 *   <li>DELETE_FLAG_FIELD：删除标志（默认未删除）</li>
 * </ul>
 *
 * <p>使用说明：</p>
 * <ul>
 *   <li>插入时：自动填充创建时间、更新时间、启用标志、删除标志</li>
 *   <li>更新时：强制更新更新时间字段</li>
 *   <li>该处理器会被 MpMetaObjectHandler 自动调用</li>
 * </ul>
 *
 * @author Cyborg
 * @since 1.0.0
 */
@Component
public class BaseMetaObjectHandler implements MetaObjectFill {

    /**
     * 插入时填充字段
     *
     * <p>在实体对象插入数据库时自动调用，填充以下字段：</p>
     * <ul>
     *   <li>INPUT_DATE：设置为当前时间</li>
     *   <li>UPDATE_DATE：设置为当前时间</li>
     *   <li>ENABLE_FLAG：设置为禁用状态（0）</li>
     *   <li>DELETE_FLAG_FIELD：设置为未删除状态（0）</li>
     * </ul>
     *
     * @param metaObject 元对象，包含实体对象的信息
     * @param metaObjectHandler MyBatis-Plus 的元对象处理器
     */
    @Override
    public void insertFill(MetaObject metaObject, MetaObjectHandler metaObjectHandler) {
        metaObjectHandler.strictInsertFill(metaObject, CommonCode.INPUT_DATE, LocalDateTime::now, LocalDateTime.class);
        metaObjectHandler.strictInsertFill(metaObject, CommonCode.UPDATE_DATE, LocalDateTime::now, LocalDateTime.class);
        metaObjectHandler.strictInsertFill(metaObject, CommonCode.ENABLE_FLAG, Integer.class, EnableFlagEnum.DISABLED.getCode());
        metaObjectHandler.strictInsertFill(metaObject, CommonCode.DELETE_FLAG_FIELD, Integer.class, DeleteFlagEnum.NOT_DELETED.getCode());
    }

    /**
     * 更新时填充字段
     *
     * <p>在实体对象更新数据库时自动调用，强制更新 UPDATE_DATE 字段为当前时间。
     * 由于 MyBatis-Plus 的默认策略是如果字段有值则不会赋值，所以使用
     * setFieldValByName 方法强制设置值。</p>
     *
     * @param metaObject 元对象，包含实体对象的信息
     * @param metaObjectHandler MyBatis-Plus 的元对象处理器
     */
    @Override
    public void updateFill(MetaObject metaObject, MetaObjectHandler metaObjectHandler) {
        // mp默认策略如果字段有值则不会赋值, 所以要强制设置值一下
        metaObjectHandler.setFieldValByName(CommonCode.UPDATE_DATE, LocalDateTime.now(), metaObject);
    }

}