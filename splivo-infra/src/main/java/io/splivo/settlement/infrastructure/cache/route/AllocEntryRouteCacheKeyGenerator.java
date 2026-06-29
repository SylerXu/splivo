package io.splivo.settlement.infrastructure.cache.route;

import java.nio.charset.StandardCharsets;

import com.google.common.hash.HashFunction;
import com.google.common.hash.Hashing;

/**
 * 分账入口路由缓存Key生成器
 * <p>
 * Key设计：按路由唯一维度缓存，对应唯一索引 (entry_code, create_partner_code, biz_type, biz_code)
 * Key格式: alloc:entry:route:{hash}
 * <p>
 * 使用MurmurHash3算法对维度信息进行hash，生成固定长度的32字符key
 * <p>
 * 该维度下的路由是一对一关系，缓存Value为单个AllocEntryRouteResult
 *
 * @author Cyborg
 * @since 2026-01-15
 */
public final class AllocEntryRouteCacheKeyGenerator {

    private static final String KEY_PREFIX = "alloc:entry:route";

    private static final String DELIMITER = ":";

    /**
     * 使用MurmurHash3_128算法，128位hash，碰撞概率极低
     */
    private static final HashFunction HASH_FUNCTION = Hashing.murmur3_128();

    private AllocEntryRouteCacheKeyGenerator() {
        throw new UnsupportedOperationException("Utility class");
    }

    /**
     * 生成路由维度的缓存Key（使用Hash缩短长度）
     * <p>
     * Key包含路由唯一维度（entryCode + createPartnerCode + bizType + bizCode）
     * 该Key对应的Value是单个分账入口路由结果
     * <p>
     * Hash算法：MurmurHash3_128，生成32字符十六进制字符串
     *
     * @param dimension 缓存维度
     * @return 缓存Key，格式：{@code alloc:entry:route:{hash}}
     */
    public static String generateAllocEntryRouteCacheDimensionKey(AllocEntryRouteCacheDimension dimension) {
        // 拼接待hash的字符串
        String hashInput = String.join(DELIMITER,
                dimension.getEntryCode(),
                dimension.getCreatePartnerCode(),
                String.valueOf(dimension.getBizType()),
                dimension.getBizCode());

        // 生成hash值（32字符的十六进制字符串）
        String hash = HASH_FUNCTION.hashString(hashInput, StandardCharsets.UTF_8).toString();

        return KEY_PREFIX + DELIMITER + hash;
    }

}
