package io.splivo.settlement.bootstrap.config.mybatis;

import com.baomidou.mybatisplus.extension.plugins.inner.InnerInterceptor;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

/**
 * MyBatis-Plus 拦截器包装类
 *
 * <p>该类用于包装 MyBatis-Plus 的内部拦截器（InnerInterceptor），
 * 并提供排序功能，确保拦截器按照正确的顺序执行。</p>
 *
 * <p>主要作用：</p>
 * <ul>
 *   <li>封装 MyBatis-Plus 的内部拦截器</li>
 *   <li>为拦截器提供排序号，控制执行顺序</li>
 *   <li>便于在配置类中统一管理和排序拦截器</li>
 * </ul>
 *
 * <p>使用场景：</p>
 * <ul>
 *   <li>分页拦截器（PaginationInnerInterceptor）</li>
 *   <li>乐观锁拦截器（OptimisticLockerInnerInterceptor）</li>
 *   <li>防止全表更新删除拦截器（BlockAttackInnerInterceptor）</li>
 *   <li>其他自定义拦截器</li>
 * </ul>
 *
 * @author Cyborg
 * @since 1.0.0
 */
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class MpInterceptor {

    /** MyBatis-Plus 内部拦截器 */
    private InnerInterceptor innerInterceptor;

    /** 拦截器排序号，数值越小优先级越高 */
    private int sortNo = 0;

}