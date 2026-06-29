package io.splivo.settlement.app.payment.dto;

import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.function.Function;
import java.util.function.Predicate;

import lombok.Data;
import lombok.experimental.Accessors;

/**
 * @author Cyborg
 * @since 2025/10/24 14:27
 */
@Data
@Accessors(chain = true)
public class AllocOrderRemarkDto {

    /**
     * 分账规则编码列表
     */
    private List<String> allocRuleCodeList;

    /**
     * 源订单来源方列表
     */
    private List<SourPartner> sourPartnerList;

    /**
     * 收单方商户信息
     */
    private AcquiredPartnerMerchantDto acquiredPartnerMerchant;

    /**
     * 分账公司名称
     */
    private String allocPartnerName;

    @Data
    public static class SourPartner {
        /**
         * 来源方编码
         */
        private String sourcePartCode;

        /**
         * 来源方名称
         */
        private String sourcePartName;


        public static SourPartner of(AllocRuleDto item) {
            return new SourPartner()
                    .setSourcePartCode(item.getSourcePartnerCode())
                    .setSourcePartName(item.getSourcePartnerName());
        }
    }


    /**
     * 创建一个根据指定键去重的 {@link Predicate} 函数，用于 {@link java.util.stream.Stream} 的过滤操作。
     * <p>
     * 该方法的核心原理是：返回的 {@code Predicate} 内部持有一个 {@link HashSet}，用于记录已出现过的键值。
     * 在流的遍历过程中，每次调用 {@code Predicate.test(T)} 时：
     * <ul>
     *     <li>使用 {@code keyExtractor} 提取元素的键值</li>
     *     <li>尝试将该键值加入内部 {@code HashSet}</li>
     *     <li>如果 {@code HashSet.add()} 返回 {@code true}，说明该键值是首次出现，则保留该元素</li>
     *     <li>如果返回 {@code false}，说明键值已存在，元素会被过滤掉</li>
     * </ul>
     * </p>
     *
     * <p><b>重要说明：</b></p>
     * <ul>
     *     <li>每次调用 {@code distinctByKey(keyExtractor)} 都会创建一个新的 {@code HashSet}，这个 HashSet 只在
     *         返回的 Predicate 生命周期内生效，不会跨调用共享状态。</li>
     *     <li>去重仅在单次 Stream 流的遍历中有效；如果需要多次流去重，应为每次流操作分别调用该方法。</li>
     *     <li>该方法适用于顺序流或并发安全场景（如果并行流，需要使用线程安全的 Set，如 {@code ConcurrentHashMap.newKeySet()}）。</li>
     * </ul>
     *
     * <p>示例用法：</p>
     * <pre>{@code
     * List<User> list = Arrays.asList(user1, user2, user3);
     * List<User> distinctUsers = list.stream()
     *                                .filter(distinctByKey(User::getId))
     *                                .collect(Collectors.toList());
     * }</pre>
     *
     * @param <T> 泛型参数，表示要进行去重操作的元素类型
     * @param keyExtractor 用于从元素中提取用于比较的键值的函数
     * @return 返回 {@link Predicate} 函数，用于过滤重复元素，保留首次出现的元素
     */
    public static <T> Predicate<T> distinctByKey(Function<? super T, ?> keyExtractor) {
        Set<Object> seen = new HashSet<>();
        return t -> seen.add(keyExtractor.apply(t));
    }

}