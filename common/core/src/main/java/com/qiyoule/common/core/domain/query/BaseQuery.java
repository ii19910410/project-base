package com.qiyoule.common.core.domain.query;

import lombok.Data;
import lombok.experimental.Accessors;

import java.util.List;

/**
 * 基础查询类
 * @author huwei
 * @date 2023/3/5 10:27
 */
@Data
@Accessors(chain = true)
public class BaseQuery {

    /**
     * 排序值
     */
    private List<SortQuery> sorts;
}
