package io.splivo.settlement.bootstrap.config.mybatis;

import com.baomidou.mybatisplus.annotation.DbType;
import com.baomidou.mybatisplus.extension.plugins.inner.BlockAttackInnerInterceptor;
import com.baomidou.mybatisplus.extension.plugins.inner.OptimisticLockerInnerInterceptor;
import com.baomidou.mybatisplus.extension.plugins.inner.PaginationInnerInterceptor;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * MyBatis-Plus 拦截器配置类
 *
 * <p>该类负责配置各种 MyBatis-Plus 内置拦截器，包括分页、乐观锁、
 * 防止全表更新删除等功能。每个拦截器都被包装成 MpInterceptor 对象，
 * 并设置相应的排序号以控制执行顺序。</p>
 *
 * <p>配置的拦截器包括：</p>
 * <ul>
 *   <li>分页拦截器：支持分页查询功能</li>
 *   <li>乐观锁拦截器：提供乐观锁机制，防止并发更新冲突</li>
 *   <li>防止全表更新删除拦截器：防止误操作导致的全表数据丢失</li>
 * </ul>
 *
 * <p>执行顺序：</p>
 * <ol>
 *   <li>分页拦截器（sortNo: 1）</li>
 *   <li>乐观锁拦截器（sortNo: 1）</li>
 *   <li>防止全表更新删除拦截器（sortNo: 2）</li>
 * </ol>
 *
 * @author Cyborg
 * @since 1.0.0
 */
@Configuration
public class MpInterceptorConfiguration {

    /**
     * 配置分页拦截器
     *
     * <p>启用 MyBatis-Plus 的分页功能，支持 MySQL 数据库。
     * 设置 optimizeJoin 为 false，避免在某些复杂查询场景下的性能问题。</p>
     *
     * @return 配置好的分页拦截器
     */
    @Bean
    public MpInterceptor paginationInnerInterceptor() {
        PaginationInnerInterceptor paginationInnerInterceptor = new PaginationInnerInterceptor(DbType.MYSQL);
        paginationInnerInterceptor.setOptimizeJoin(false);
        return new MpInterceptor(paginationInnerInterceptor, 1);
    }

    /**
     * 配置乐观锁拦截器
     *
     * <p>启用 MyBatis-Plus 的乐观锁功能，通过版本号机制防止并发更新冲突。
     * 当实体类中包含 @Version 注解的字段时，会自动进行版本检查。</p>
     *
     * @return 配置好的乐观锁拦截器
     */
    @Bean
    public MpInterceptor optimisticLockerInnerInterceptor() {
        return new MpInterceptor(new OptimisticLockerInnerInterceptor(), 1);
    }

    /**
     * 配置防止全表更新删除拦截器
     *
     * <p>防止误操作导致的全表数据更新或删除，提高数据安全性。
     * 当执行 UPDATE 或 DELETE 语句时，如果没有 WHERE 条件，会抛出异常。</p>
     *
     * @return 配置好的防止全表更新删除拦截器
     */
    @Bean
    public MpInterceptor blockAttackInnerInterceptor() {
        return new MpInterceptor(new BlockAttackInnerInterceptor(), 2);
    }

}