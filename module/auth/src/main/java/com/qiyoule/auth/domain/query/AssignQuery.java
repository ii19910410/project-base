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
public class AssignQuery implements Serializable {

    /**
     * 宿主对象id
     */
    private String id;

    /**
     * 分配id列表
     */
    private List<String> assignIds;

}
