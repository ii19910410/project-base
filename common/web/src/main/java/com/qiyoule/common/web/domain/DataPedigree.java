package com.qiyoule.common.web.domain;

import lombok.Data;
import lombok.experimental.Accessors;

import java.io.Serializable;

/**
 * 数据族谱类，标识级联数据之间的关系
 * @author huwei
 * @date 2023/11/19 10:30
 */
@Data
@Accessors(chain = true)
public class DataPedigree implements Serializable {

    /**
     * 家族编码
     */
    private String familyId;

    /**
     * 父级编码
     */
    private String parentId;

    /**
     * 族谱
     */
    private String pedigree;

    /**
     * 世代；
     */
    private Integer generation;
}
