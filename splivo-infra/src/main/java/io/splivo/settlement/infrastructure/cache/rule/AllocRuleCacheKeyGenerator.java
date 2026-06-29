package io.splivo.settlement.infrastructure.cache.rule;

import java.nio.charset.StandardCharsets;

import com.google.common.hash.HashFunction;
import com.google.common.hash.Hashing;

/**
 * 分账规则缓存Key生成器
 * <p>
 * Key设计：按规则维度全量缓存，不包含sourcePartnerCodeSet
 * Key格式: alloc:rule:set:{hash}
 * <p>
 * 使用MurmurHash3算法对维度信息进行hash，生成固定长度的32字符key
 * <p>
 * 该维度下的所有规则会被完整缓存，业务层根据sourcePartnerCodeSet进行过滤匹配
 *
 * @author cyborgee
 * @since 2025-12-17
 */
public final class AllocRuleCacheKeyGenerator {

    private static final String KEY_PREFIX = "alloc:rule:set";

    private static final String DELIMITER = ":";

    /**
     * 使用MurmurHash3_128算法，128位hash，碰撞概率极低
     */
    private static final HashFunction HASH_FUNCTION = Hashing.murmur3_128();

    private AllocRuleCacheKeyGenerator() {
        throw new UnsupportedOperationException("Utility class");
    }

    /**
     * 生成规则维度的缓存Key（使用Hash缩短长度）
     * <p>
     * Key只包含规则维度（initiatorPartnerCode + bizType + bizCode），不包含sourcePartnerCodeSet
     * 该Key对应的Value是该维度下的所有分账规则
     * <p>
     * Hash算法：MurmurHash3_128，生成32字符十六进制字符串
     *
     * @param dimension 缓存维度
     * @return 缓存Key，格式：{@code alloc:rule:set:{hash}}
     */
    public static String generateAllocRuleCacheDimensionKey(AllocRuleCacheDimension dimension) {
        // 拼接待hash的字符串
        String hashInput = String.join(DELIMITER,
                dimension.getInitiatorPartnerCode(),
                String.valueOf(dimension.getBizType()),
                dimension.getBizCode());

        // 生成hash值（32字符的十六进制字符串）
        String hash = HASH_FUNCTION.hashString(hashInput, StandardCharsets.UTF_8)
                .toString();

        return KEY_PREFIX + DELIMITER + hash;
    }

}

