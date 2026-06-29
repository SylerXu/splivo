package io.splivo.settlement.infrastructure.entity;

/**
 * 实体类转换为结果类的接口
 *
 * <p>设计理念：</p>
 * <ol>
 *   <li>数据库实体类职责单一，只负责数据持久化</li>
 *   <li>结果类负责API展示，包含OpenAPI注解等</li>
 *   <li>通过MapStruct进行高性能对象映射</li>
 * </ol>
 *
 * @param <T> 结果类类型
 * @author Splivo Team
 * @since 2.2.0
 */
public interface ToResult<T> {

    /**
     * 将当前实体转换为结果类
     *
     * @return 转换后的结果类对象
     */
    T toResult();
}
