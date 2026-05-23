package com.qiyoule.auth.domain.query;

import com.qiyoule.common.core.domain.query.PageQuery;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.Accessors;

import java.io.Serializable;

/**
* @author: auth
* @date: 2022-12-12
*/
@Data
@Accessors(chain = true)
@EqualsAndHashCode(callSuper = false)
public class RoleQuery extends PageQuery implements Serializable {

    /**
     * 名称
     */
    private String name;

    /**
     * 描述
     */
    private String notes;

}
