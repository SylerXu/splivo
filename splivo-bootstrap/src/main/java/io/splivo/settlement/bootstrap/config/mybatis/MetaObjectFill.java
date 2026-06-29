package io.splivo.settlement.bootstrap.config.mybatis;

import com.baomidou.mybatisplus.core.handlers.MetaObjectHandler;
import org.apache.ibatis.reflection.MetaObject;

/**
 * 元对象填充接口
 *
 * <p>该接口定义了 MyBatis-Plus 元对象填充的标准方法，用于在实体对象插入和更新时
 * 自动填充某些字段的值，如创建时间、更新时间、删除标志等。</p>
 *
 * <p>主要功能：</p>
 * <ul>
 *   <li>定义插入时的字段填充逻辑</li>
 *   <li>定义更新时的字段填充逻辑</li>
 *   <li>提供默认的空实现，子类可以根据需要重写</li>
 * </ul>
 *
 * <p>使用场景：</p>
 * <ul>
 *   <li>自动填充创建时间和更新时间</li>
 *   <li>自动填充创建人和更新人</li>
 *   <li>自动设置删除标志</li>
 *   <li>自动设置启用/禁用标志</li>
 * </ul>
 *
 * <p>实现类需要被 Spring 容器管理，并通过 MpMetaObjectHandler 进行统一调用。</p>
 *
 * @author Cyborg
 * @since 1.0.0
 */
public interface MetaObjectFill {

    /**
     * 插入时填充字段
     *
     * <p>在实体对象插入数据库时自动调用，用于填充某些字段的默认值。
     * 例如：创建时间、更新时间、删除标志、启用标志等。</p>
     *
     * @param metaObject 元对象，包含实体对象的信息
     * @param metaObjectHandler MyBatis-Plus 的元对象处理器
     */
    default void insertFill(MetaObject metaObject, MetaObjectHandler metaObjectHandler) {
    }

    /**
     * 更新时填充字段
     *
     * <p>在实体对象更新数据库时自动调用，用于填充某些字段的值。
     * 例如：更新时间、更新人等。</p>
     *
     * @param metaObject 元对象，包含实体对象的信息
     * @param metaObjectHandler MyBatis-Plus 的元对象处理器
     */
    default void updateFill(MetaObject metaObject, MetaObjectHandler metaObjectHandler) {
    }
}