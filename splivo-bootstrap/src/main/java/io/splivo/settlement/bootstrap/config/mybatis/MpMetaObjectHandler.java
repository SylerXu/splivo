package io.splivo.settlement.bootstrap.config.mybatis;

import java.util.List;

import com.baomidou.mybatisplus.core.handlers.MetaObjectHandler;
import lombok.RequiredArgsConstructor;
import org.apache.ibatis.reflection.MetaObject;

import org.springframework.stereotype.Component;

/**
 * MyBatis-Plus 元对象处理器
 *
 * <p>该类实现了 MyBatis-Plus 的 MetaObjectHandler 接口，作为元对象填充的统一入口。
 * 通过收集所有实现了 MetaObjectFill 接口的处理器，在实体对象插入和更新时
 * 统一调用所有处理器的填充方法。</p>
 *
 * <p>主要功能：</p>
 * <ul>
 *   <li>统一管理所有元对象填充处理器</li>
 *   <li>在插入时调用所有处理器的 insertFill 方法</li>
 *   <li>在更新时调用所有处理器的 updateFill 方法</li>
 *   <li>支持多个填充处理器同时工作</li>
 * </ul>
 *
 * <p>工作流程：</p>
 * <ol>
 *   <li>Spring 容器启动时收集所有 MetaObjectFill 实现类</li>
 *   <li>实体对象插入时，遍历所有处理器执行 insertFill</li>
 *   <li>实体对象更新时，遍历所有处理器执行 updateFill</li>
 * </ol>
 *
 * <p>使用场景：</p>
 * <ul>
 *   <li>基础字段填充（BaseMetaObjectHandler）</li>
 *   <li>业务特定字段填充（自定义 MetaObjectFill 实现）</li>
 *   <li>多租户字段填充</li>
 *   <li>审计字段填充</li>
 * </ul>
 *
 * @author Cyborg
 * @since 1.0.0
 */
@Component
@RequiredArgsConstructor
public class MpMetaObjectHandler implements MetaObjectHandler {

    /** 所有元对象填充处理器的列表 */
    private final List<MetaObjectFill> metaObjectFills;

    /**
     * 插入时填充字段
     *
     * <p>在实体对象插入数据库时自动调用，遍历所有 MetaObjectFill 实现类，
     * 依次调用它们的 insertFill 方法，实现字段的自动填充。</p>
     *
     * @param metaObject 元对象，包含实体对象的信息
     */
    @Override
    public void insertFill(MetaObject metaObject) {
        metaObjectFills.forEach(metaObjectFill -> metaObjectFill.insertFill(metaObject, this));
    }

    /**
     * 更新时填充字段
     *
     * <p>在实体对象更新数据库时自动调用，遍历所有 MetaObjectFill 实现类，
     * 依次调用它们的 updateFill 方法，实现字段的自动填充。</p>
     *
     * @param metaObject 元对象，包含实体对象的信息
     */
    @Override
    public void updateFill(MetaObject metaObject) {
        metaObjectFills.forEach(metaObjectFill -> metaObjectFill.updateFill(metaObject, this));
    }

}