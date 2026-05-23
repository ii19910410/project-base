package com.qiyoule.common.core.domain.query;

import lombok.Data;
import lombok.experimental.Accessors;

/**
 * 排序参数
 * @author huwei
 * @date 2023/1/26 16:21
 */
@Data
@Accessors(chain = true)
public class SortQuery {
    /**
     * 排序字段名
     */
    private String name;
    /**
     * 正序
     */
    private boolean desc;
}
