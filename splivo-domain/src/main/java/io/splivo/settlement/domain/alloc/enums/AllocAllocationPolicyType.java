package io.splivo.settlement.domain.alloc.enums;

/**
 * @author Cyborg
 * @since 2026/2/2 15:05
 */
public enum AllocAllocationPolicyType {

    /**
     * 最大余数法（Largest Remainder）：
     * 按比例计算分配金额，先取整数部分（向下取整），
     * 再将剩余金额按余数从大到小分配。
     */
    LARGEST_REMAINDER,

    /**
     * 优先承载方（Priority Bearer）：
     * 先按比例分配非承载方金额，
     * 承载方获得剩余金额保证总和正确。
     */
    PRIORITY_BEARER,

    /**
     * 预约束分配（Pre Constraint）：
     * 在分配前对各项金额施加约束条件（如最小值或最大值），
     * 再进行分配。
     */
    PRE_CONSTRAINT,

    /**
     * 尾差法（Tail Difference）：
     * 根据分配结果的尾数差异对金额进行微调，确保总金额精确。
     */
    TAIL_DIFFERENCE
}
