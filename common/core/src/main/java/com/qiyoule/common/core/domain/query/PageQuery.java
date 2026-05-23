package com.qiyoule.common.core.domain.query;

import lombok.Data;
import lombok.experimental.Accessors;

/**
 * 分页查询参数类
 * @author huwei
 * @date 2022/7/19 21:27
 */
@Data
@Accessors(chain = true)
public class PageQuery extends BaseQuery {

    /**
     * 页码
     */
    private Integer pageNum = 1;
    /**
     * 页展示数量
     */
    private Integer pageSize = 20;

}
