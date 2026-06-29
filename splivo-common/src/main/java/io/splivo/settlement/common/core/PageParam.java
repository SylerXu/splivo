package io.splivo.settlement.common.core;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

/**
 * 分页查询参数
 * <p>
 * 用于封装分页查询的页码和每页显示条数
 * </p>
 *
 * @author Splivo Team
 * @since 2.2.0
 */
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class PageParam {

    /**
     * 当前页
     */
    private long pageNo = 1;

    /**
     * 每页显示条数，默认 10
     */
    private long pageSize = 10;
}
