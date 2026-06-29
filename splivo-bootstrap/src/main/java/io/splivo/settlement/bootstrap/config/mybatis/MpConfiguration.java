package io.splivo.settlement.bootstrap.config.mybatis;

import java.util.Comparator;
import java.util.List;

import com.baomidou.mybatisplus.extension.plugins.MybatisPlusInterceptor;
import lombok.RequiredArgsConstructor;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * MyBatis-Plus 配置类
 *
 * <p>该类负责配置 MyBatis-Plus 的拦截器，用于增强 SQL 执行功能。
 * 通过收集所有实现了 MpInterceptor 接口的拦截器，并按照排序号进行排序，
 * 最终组装成 MybatisPlusInterceptor 实例。</p>
 *
 * <p>主要功能：</p>
 * <ul>
 *   <li>自动收集所有 MyBatis-Plus 拦截器</li>
 *   <li>按照拦截器的排序号进行排序</li>
 *   <li>将排序后的拦截器添加到 MybatisPlusInterceptor 中</li>
 * </ul>
 *
 * @author Cyborg
 * @since 1.0.0
 */
@Configuration
@RequiredArgsConstructor
public class MpConfiguration {

    /**
     * 配置 MyBatis-Plus 拦截器
     *
     * <p>使用多个功能需要注意顺序关系，建议使用如下顺序：</p>
     * <ol>
     *   <li>多租户、动态表名</li>
     *   <li>分页、乐观锁</li>
     *   <li>SQL性能规范、防止全表更新与删除</li>
     * </ol>
     *
     * <p>总结：对SQL进行单次改造的优先放入，不对SQL进行改造的最后放入</p>
     *
     * @param interceptors 所有实现了 MpInterceptor 接口的拦截器列表
     * @return 配置好的 MybatisPlusInterceptor 实例
     */
    @Bean
    public MybatisPlusInterceptor mybatisPlusInterceptor(List<MpInterceptor> interceptors) {
        MybatisPlusInterceptor interceptor = new MybatisPlusInterceptor();
        interceptors.stream()
                .sorted(Comparator.comparing(MpInterceptor::getSortNo))
                .map(MpInterceptor::getInnerInterceptor)
                .forEach(interceptor::addInnerInterceptor);

        return interceptor;
    }

}