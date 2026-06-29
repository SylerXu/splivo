package io.splivo.settlement.domain.alloc.strategy;

/**
 * 分账明细编码生成器
 * <p>
 * 不同实现在构造时确定生成策略，调用方无需感知并发标志等细节
 * </p>
 */
@FunctionalInterface
public interface AllocOrderItemCodeGenerator {

    /**
     * 生成分账明细编码
     *
     * @return 唯一的明细编码
     */
    String generate();
}
