package io.splivo.settlement.bootstrap.config.idgenerator;

import lombok.Getter;

import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.boot.context.properties.bind.ConstructorBinding;
import org.springframework.boot.context.properties.bind.DefaultValue;

/**
 * 雪花算法 ID 生成器配置
 *
 * <p>配置前缀：<code>settlement.id-generator</code></p>
 *
 * <p>主要用于定义分布式 ID 生成的参数，包括：
 * <ul>
 *   <li>节点编号（workerId）</li>
 *   <li>机器码位长（workerIdBitLength）</li>
 *   <li>序列号位长（seqBitLength）</li>
 *   <li>基准时间戳（baseTime）</li>
 * </ul>
 * </p>
 *
 * <p>示例配置：</p>
 * <pre>
 * settlement:
 *   id-generator:
 *     worker-id: 3
 *     worker-id-bit-length: 5
 *     seq-bit-length: 7
 *     base-time: 1704067200000
 * </pre>
 */
@Getter
@ConfigurationProperties(prefix = "settlement.id-generator")
public final class IdGeneratorProperties {

    /**
     * 工作节点编号（WorkerId）
     * <p>取值范围：0 ~ (2^workerIdBitLength - 1)</p>
     * <p>用于区分不同微服务或不同实例，确保分布式环境下生成的 ID 唯一。</p>
     * <p>示例：在 16 个核心微服务中可分别设置为 0 ~ 15。</p>
     */
    private final short workerId;

    /**
     * 机器码位长（WorkerIdBitLength）
     * <p>默认值：6（支持最多 64 个节点）</p>
     * <p>推荐值：5（支持 32 个节点），适合当前 16 服务架构。</p>
     * <p>与序列号位长之和不应超过 22。</p>
     */
    private final byte workerIdBitLength;

    /**
     * 序列号位长（SeqBitLength）
     * <p>默认值：7（每毫秒可生成 128 个唯一 ID）</p>
     * <p>取值范围：3 ~ 21</p>
     * <p>用于控制单节点在同一毫秒内的并发生成能力。</p>
     */
    private final byte seqBitLength;

    /**
     * 基准时间（BaseTime）
     * <p>默认值：1704067200000L（2024-01-01 00:00:00 UTC+8）</p>
     * <p>用于计算时间戳偏移量，生成的 ID 实际包含的是相对时间差。</p>
     * <p>要求：不能大于系统当前时间，否则可能导致 ID 回拨错误。</p>
     */
    private final long baseTime;

    @ConstructorBinding
    public IdGeneratorProperties(
            @DefaultValue("0") short workerId,
            @DefaultValue("6") byte workerIdBitLength,
            @DefaultValue("7") byte seqBitLength,
            @DefaultValue("1704067200000") long baseTime) {
        this.workerId = workerId;
        this.workerIdBitLength = workerIdBitLength;
        this.seqBitLength = seqBitLength;
        this.baseTime = baseTime;
    }
}

