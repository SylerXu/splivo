package io.splivo.settlement.common.core;

import java.math.BigDecimal;
import java.util.Collections;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonInclude;

/**
 * 分页结果封装类
 * <p>
 * 封装分页查询的结果数据，包含记录列表、总数、分页信息和可选的汇总信息
 * </p>
 *
 * @param <T> 记录类型
 * @author Splivo Team
 * @since 2.2.0
 */
public class PageResult<T> {

    /**
     * 查询数据列表
     */
    private List<T> records = Collections.emptyList();

    /**
     * 总数
     */
    private Long total = 0L;

    /**
     * 每页显示条数，默认 10
     */
    private Long pageSize = 10L;

    /**
     * 当前页
     */
    private Long pageNo = 1L;

    /**
     * 汇总信息：记录总数（用于聚合统计）
     */
    @JsonInclude(JsonInclude.Include.NON_NULL)
    private Long count;

    /**
     * 汇总信息：金额总和（用于聚合统计）
     */
    @JsonInclude(JsonInclude.Include.NON_NULL)
    private BigDecimal totalAmount;

    public List<T> getRecords() {
        return records;
    }

    public PageResult<T> setRecords(List<T> records) {
        this.records = records;
        return this;
    }

    public Long getTotal() {
        return total;
    }

    public PageResult<T> setTotal(Long total) {
        this.total = total;
        return this;
    }

    public Long getPageSize() {
        return pageSize;
    }

    public PageResult<T> setPageSize(Long pageSize) {
        this.pageSize = pageSize;
        return this;
    }

    public Long getPageNo() {
        return pageNo;
    }

    public PageResult<T> setPageNo(Long pageNo) {
        this.pageNo = pageNo;
        return this;
    }

    public Long getCount() {
        return count;
    }

    public PageResult<T> setCount(Long count) {
        this.count = count;
        return this;
    }

    public BigDecimal getTotalAmount() {
        return totalAmount;
    }

    public PageResult<T> setTotalAmount(BigDecimal totalAmount) {
        this.totalAmount = totalAmount;
        return this;
    }

    /**
     * 创建一个空的分页结果对象
     * <p>根据分页参数创建一个空的分页结果，其中记录列表为空，总记录数为0</p>
     *
     * @param <T>       泛型参数，表示分页结果中记录的类型
     * @param pageParam 分页参数，包含页码和每页显示条数信息
     * @return 返回一个空的分页结果对象，记录列表为空，总记录数为0
     */
    public static <T> PageResult<T> empty(PageParam pageParam) {
        PageResult<T> emptyResult = new PageResult<>();
        emptyResult.setRecords(List.of());
        emptyResult.setTotal(0L);
        emptyResult.setPageNo(pageParam.getPageNo());
        emptyResult.setPageSize(pageParam.getPageSize());
        return emptyResult;
    }


    /**
     * 根据记录列表、总记录数和分页参数创建PageResult对象
     * <p>将提供的记录列表和总记录数等信息封装到PageResult对象中</p>
     *
     * @param <T>       泛型参数，表示分页结果中记录的类型
     * @param records   记录列表，包含当前页的数据
     * @param total     总记录数，用于分页计算
     * @param pageParam 分页参数，包含页码和每页显示条数信息
     * @return 返回封装了分页数据的PageResult对象
     */
    public static <T> PageResult<T> of(List<T> records, long total, PageParam pageParam) {
        PageResult<T> emptyResult = new PageResult<>();
        emptyResult.setRecords(records);
        emptyResult.setTotal(total);
        emptyResult.setPageNo(pageParam.getPageNo());
        emptyResult.setPageSize(pageParam.getPageSize());
        return emptyResult;
    }

    /**
     * 根据记录列表、总记录数和分页信息创建PageResult对象
     * <p>将提供的记录列表和总记录数等信息封装到PageResult对象中</p>
     *
     * @param <T>      泛型参数，表示分页结果中记录的类型
     * @param records  记录列表，包含当前页的数据
     * @param total    总记录数，用于分页计算
     * @param pageNo   当前页码
     * @param pageSize 每页显示条数
     * @return 返回封装了分页数据的PageResult对象
     */
    public static <T> PageResult<T> of(List<T> records, long total, long pageNo, long pageSize) {
        PageResult<T> emptyResult = new PageResult<>();
        emptyResult.setRecords(records);
        emptyResult.setTotal(total);
        emptyResult.setPageNo(pageNo);
        emptyResult.setPageSize(pageSize);
        return emptyResult;
    }
}
