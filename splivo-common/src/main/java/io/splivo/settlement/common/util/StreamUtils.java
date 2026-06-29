package io.splivo.settlement.common.util;

import java.math.BigDecimal;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.function.BiFunction;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import one.util.streamex.StreamEx;

/**
 * 提供基于 Java Stream 与 {@link StreamEx} 的集合操作工具方法。
 * <p>
 * 本类封装了常用的流式操作，例如映射、分组、求和与排序等，
 * 以简化集合处理逻辑并提高代码可读性。所有方法在集合为空时均能安全执行。
 * </p>
 *
 * <p><strong>示例：</strong></p>
 * <pre>{@code
 * BigDecimal total = StreamUtils.sumBigDecimal(items, Item::getAmount);
 * List<Item> sorted = StreamUtils.sortedBy(items, Item::getName);
 * Map<String, List<Item>> grouped = StreamUtils.groupBy(items, Item::getCategory);
 * }</pre>
 *
 * @author Splivo Team
 * @since 2.2.0
 */
public class StreamUtils {

    /**
     * 计算集合中 {@link BigDecimal} 字段的总和。
     * <p>
     * 通过给定的映射函数，将每个元素转换为 {@link BigDecimal}，
     * 然后使用 {@link BigDecimal#add(BigDecimal)} 进行累加。
     * </p>
     *
     * @param <T>     集合元素类型
     * @param items   输入集合；可为空集合但不可为 {@code null}
     * @param mapper  从元素中提取 {@link BigDecimal} 值的映射函数
     * @return 所有映射值的总和；若集合为空则返回 {@link BigDecimal#ZERO}
     * @throws NullPointerException 当 {@code mapper} 为 {@code null} 时抛出
     */
    public static <T> BigDecimal sumBigDecimal(Collection<T> items, Function<T, BigDecimal> mapper) {
        return StreamEx.of(items)
                .map(mapper)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
    }

    /**
     * 按指定键进行升序排序。
     * <p>
     * 使用给定的键提取函数提取排序字段，并返回一个新的已排序列表。
     * </p>
     *
     * @param <T>          元素类型
     * @param <R>          键类型，必须实现 {@link Comparable}
     * @param items        需要排序的集合；可为空集合但不可为 {@code null}
     * @param keyExtractor 用于提取排序键的函数
     * @return 排序后的新列表
     * @throws NullPointerException 当 {@code keyExtractor} 为 {@code null} 时抛出
     */
    public static <T, R extends Comparable<? super R>> List<T> sortedBy(Collection<T> items, Function<T, R> keyExtractor) {
        return StreamEx.of(items).sortedBy(keyExtractor).toList();
    }

    /**
     * 按指定键进行降序排序。
     * <p>
     * 使用给定的键提取函数提取排序字段，并返回一个新的降序列表。
     * </p>
     *
     * @param <T>          元素类型
     * @param <R>          键类型，必须实现 {@link Comparable}
     * @param items        需要排序的集合；可为空集合但不可为 {@code null}
     * @param keyExtractor 用于提取排序键的函数
     * @return 按键降序排序后的新列表
     * @throws NullPointerException 当 {@code keyExtractor} 为 {@code null} 时抛出
     */
    public static <T, R extends Comparable<? super R>> List<T> sortedByDesc(Collection<T> items, Function<T, R> keyExtractor) {
        return StreamEx.of(items).sorted(Comparator.comparing(keyExtractor).reversed()).toList();
    }

    /**
     * 按指定分类函数对集合元素进行分组。
     * <p>
     * 每个元素根据分类函数的返回值被分配到对应的分组中。
     * </p>
     *
     * @param <T>        元素类型
     * @param <K>        分组键类型
     * @param items      需要分组的集合；可为空集合但不可为 {@code null}
     * @param classifier 分类函数，用于生成分组键
     * @return 按键分组后的 {@link Map}，键为分组标识，值为属于该分组的元素列表
     * @throws NullPointerException 当 {@code classifier} 为 {@code null} 时抛出
     */
    public static <T, K> Map<K, List<T>> groupBy(Collection<T> items, Function<T, K> classifier) {
        return StreamEx.of(items).groupingBy(classifier);
    }

    /**
     * 将列表元素映射为另一种类型。
     * <p>
     * 若源列表为 {@code null} 或为空，则返回不可变的空列表。
     * </p>
     *
     * @param <T>         源列表元素类型
     * @param <R>         目标列表元素类型
     * @param sourceList  源列表，可为 {@code null}
     * @param mapper      映射函数
     * @return 映射后的新列表；若输入为空则返回 {@link Collections#emptyList()}
     * @throws NullPointerException 当 {@code mapper} 为 {@code null} 时抛出
     */
    public static <T, R> List<R> mapToList(List<T> sourceList, Function<T, R> mapper) {
        if (sourceList == null || sourceList.isEmpty()) {
            return Collections.emptyList();
        }
        return sourceList.stream().map(mapper).toList();
    }


    /**
     * 将列表元素映射并展开为另一种类型的列表（flatMap 语义）。
     * <p>
     * 每个源元素可映射为一个集合，最终结果会将所有集合元素打平成一个列表。
     * 若源列表为 {@code null} 或为空，则返回不可变的空列表。
     * </p>
     *
     * @param <T>         源列表元素类型
     * @param <R>         目标列表元素类型
     * @param sourceList  源列表，可为 {@code null}
     * @param mapper      映射函数，返回待展开的集合
     * @return 展开后的新列表；若输入为空则返回 {@link Collections#emptyList()}
     * @throws NullPointerException 当 {@code mapper} 为 {@code null} 时抛出
     */
    public static <T, R> List<R> flatMapToList(List<T> sourceList, Function<T, ? extends Collection<R>> mapper) {

        if (sourceList == null || sourceList.isEmpty()) {
            return Collections.emptyList();
        }

        return sourceList.stream().map(mapper).flatMap(Collection::stream).toList();
    }


    /**
     * 将集合元素映射为 {@link Set}。
     * <p>
     * 通过给定的映射函数，将集合中的每个元素转换为另一种类型，
     * 并收集到 {@link Set} 中，自动去重。
     * </p>
     *
     * @param <T>      源集合元素类型
     * @param <R>      目标 Set 元素类型
     * @param items    输入集合；可为空集合但不可为 {@code null}
     * @param mapper   映射函数，用于将元素转换为目标类型
     * @return 映射后的 {@link Set}；若集合为空则返回空 Set
     * @throws NullPointerException 当 {@code mapper} 为 {@code null} 时抛出
     */
    public static <T, R> Set<R> mapToSet(Collection<T> items, Function<T, R> mapper) {
        if (items == null || items.isEmpty()) {
            return Collections.emptySet();
        }
        return items.stream().map(mapper).collect(Collectors.toSet());
    }

    /**
     * 将集合转换为不可变的 Map。
     * <p>
     * 使用给定的键提取函数和元素映射函数，将集合元素转换为不可变的 {@link Map}。
     * 若存在重复键，则会抛出 {@link IllegalStateException}。
     * </p>
     *
     * @param <T>           集合元素类型
     * @param <K>           键类型
     * @param <V>           值类型
     * @param items         输入集合；可为空集合但不可为 {@code null}
     * @param keyMapper     键提取函数
     * @param valueMapper   值映射函数
     * @return 一个不可修改的 {@link Map}，若集合为空则返回空 Map
     * @throws NullPointerException  当 {@code keyMapper} 或 {@code valueMapper} 为 {@code null} 时抛出
     * @throws IllegalStateException 当存在重复键时抛出
     */
    public static <T, K, V> Map<K, V> toUnmodifiableMap(
            Collection<T> items,
            Function<? super T, ? extends K> keyMapper,
            Function<? super T, ? extends V> valueMapper) {

        if (items == null || items.isEmpty()) {
            return Collections.emptyMap();
        }
        return items.stream()
                .collect(Collectors.toUnmodifiableMap(keyMapper, valueMapper));
    }

    /**
     * 将集合转换为不可变的 Map（Guava 实现）。
     * <p>
     * 使用给定的键提取函数和元素映射函数，将集合元素转换为不可变的
     * {@link com.google.common.collect.ImmutableMap}。
     * 若存在重复键，则会在构建阶段抛出 {@link IllegalArgumentException}。
     * </p>
     *
     * @param <T>           集合元素类型
     * @param <K>           键类型
     * @param <V>           值类型
     * @param items         输入集合；可为空集合但不可为 {@code null}
     * @param keyMapper     键提取函数
     * @param valueMapper   值映射函数
     * @return 一个不可修改的 {@link Map}，若集合为空则返回空 Map
     * @throws NullPointerException     当 {@code keyMapper} 或 {@code valueMapper} 为 {@code null} 时抛出
     * @throws IllegalArgumentException 当存在重复键时抛出
     */
    public static <T, K, V> Map<K, V> toImmutableMap(
            Collection<T> items,
            Function<? super T, ? extends K> keyMapper,
            Function<? super T, ? extends V> valueMapper) {

        if (items == null || items.isEmpty()) {
            return com.google.common.collect.ImmutableMap.of();
        }

        return items.stream()
                .collect(com.google.common.collect.ImmutableMap.toImmutableMap(
                        keyMapper,
                        valueMapper
                ));
    }


    /**
     * 将集合转换为 Map。
     *
     * @param collection  原始集合
     * @param keyMapper   key 提取函数
     * @param valueMapper value 提取函数
     * @param <T>         集合元素类型
     * @param <K>         key 类型
     * @param <V>         value 类型
     * @return Map<K, V>
     */
    public static <T, K, V> Map<K, V> toMap(Collection<T> collection,
            Function<? super T, ? extends K> keyMapper,
            Function<? super T, ? extends V> valueMapper) {
        if (collection == null || collection.isEmpty()) {
            return Map.of();
        }
        return collection.stream().collect(Collectors.toMap(keyMapper, valueMapper));
    }


    /**
     * 将两个 {@link Stream} 按顺序进行 Zip 操作，并使用提供的 {@link BiFunction} 对应元素组合。
     * <p>
     * 返回的流长度等于两个输入流长度的较小值。
     * <p>
     * 内部实现会将两个输入流完整消费并转换为 {@link io.vavr.collection.List}，因此
     * 仅适用于 <strong>有限且合理大小的流</strong>。
     * <p>
     * 使用示例：
     * <pre>{@code
     * Stream<String> s1 = Stream.of("a", "b", "c");
     * Stream<Integer> s2 = Stream.of(1, 2);
     * Stream<String> zipped = SequenceUtils.zipOrdered(s1, s2, (str, num) -> str + num);
     * // 结果: ["a1", "b2"]
     * }</pre>
     * <p>
     * <strong>注意事项：</strong>
     * <ul>
     *     <li>返回流的长度取两个输入流长度的最小值。</li>
     *     <li>不支持无限流，否则可能导致阻塞或内存溢出。</li>
     *     <li>元素顺序保持与原始流一致。</li>
     *     <li>该方法不是惰性操作，调用时会立即完全消费两个流。</li>
     * </ul>
     *
     * @param a      第一个输入流，不可为 {@code null}
     * @param b      第二个输入流，不可为 {@code null}
     * @param zipper 用于组合两个流中对应元素的函数，不可为 {@code null}
     * @param <A>    第一个流元素类型
     * @param <B>    第二个流元素类型
     * @param <R>    组合后的元素类型
     * @return 包含组合结果的 {@link Stream}
     * @throws NullPointerException 如果任意参数为 {@code null}
     */
    public static <A, B, R> Stream<R> zipOrdered(
            Stream<A> a,
            Stream<B> b,
            BiFunction<A, B, R> zipper) {

        var listA = io.vavr.collection.List.ofAll(a); // 第一个流 -> Vavr List
        var listB = io.vavr.collection.List.ofAll(b); // 第二个流 -> Vavr List

        return listA.zipWith(listB, zipper).toJavaStream();
    }


    /**
     * 将两个 {@link java.util.List} 按顺序进行 Zip 操作，并使用提供的 {@link BiFunction} 对应元素组合。
     * <p>
     * 返回的新 {@link java.util.List} 长度等于两个输入列表长度的较小值。
     * <p>
     * 内部实现使用 Vavr {@link io.vavr.collection.List} 的 {@code zipWith} 方法，
     * 保证函数式风格，并且不修改原列表。
     * <p>
     * 使用示例：
     * <pre>{@code
     * List<String> l1 = List.of("a", "b", "c");
     * List<Integer> l2 = List.of(1, 2);
     * List<String> zipped = SequenceUtils.zipOrderedList(l1, l2, (str, num) -> str + num);
     * // 结果: ["a1", "b2"]
     * }</pre>
     * <p>
     * <strong>注意事项：</strong>
     * <ul>
     *     <li>返回列表长度取两个输入列表长度的最小值。</li>
     *     <li>输入列表可以为空，但不可为 {@code null}。</li>
     *     <li>元素顺序保持与原始列表一致。</li>
     *     <li>该方法内部使用 Vavr List 进行组合，保证函数式处理。</li>
     * </ul>
     *
     * @param listA  第一个输入列表，不可为 {@code null}
     * @param listB  第二个输入列表，不可为 {@code null}
     * @param zipper 用于组合两个列表中对应元素的函数，不可为 {@code null}
     * @param <A>    第一个列表元素类型
     * @param <B>    第二个列表元素类型
     * @param <R>    组合后的元素类型
     * @return 包含组合结果的 {@link java.util.List}
     * @throws NullPointerException 如果任意参数为 {@code null}
     */
    public static <A, B, R> java.util.List<R> zipOrderedList(
            java.util.List<A> listA,
            java.util.List<B> listB,
            BiFunction<A, B, R> zipper) {

        Objects.requireNonNull(listA, "listA must not be null");
        Objects.requireNonNull(listB, "listB must not be null");
        Objects.requireNonNull(zipper, "zipper must not be null");

        return io.vavr.collection.List.ofAll(listA)
                .zipWith(io.vavr.collection.List.ofAll(listB), zipper)
                .toJavaList();
    }

}
