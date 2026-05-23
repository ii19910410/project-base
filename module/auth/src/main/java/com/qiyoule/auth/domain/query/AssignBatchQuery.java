package com.qiyoule.auth.domain.query;

import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.util.List;

/**
* @author: auth
* @date: 2022-11-11
*/
@Data
@Accessors(chain = true)
@EqualsAndHashCode(callSuper = false)
public class AssignBatchQuery implements Serializable {

    /**
     * 宿主id列表
     */
    private List<String> ids;

    /**
     * 分配id列表
     */
    private List<String> assignIds;

    /**
     * 删除id列表
     */
    private List<String> removeIds;

}
