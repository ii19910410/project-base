package com.qiyoule.auth.domain.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import java.time.LocalDateTime;
import java.io.Serializable;

import com.qiyoule.common.web.domain.DataPedigree;
import lombok.Data;
import lombok.experimental.Accessors;

/**
*
 * 菜单
* @author: auth
* @date: 2022-12-12
*/
@Data
@Accessors(chain = true)
public class MenuPermission extends DataPedigree implements Serializable {

    private static final long serialVersionUID = 1L;

    @TableId(value = "id", type = IdType.AUTO)
    private Integer id;

    /**
     * id
     */
    private String uid;

    /**
     * 名称
     */
    private String name;

    /**
     * 描述
     */
    private String notes;

    /**
     * 图标
     */
    private String icon;

    /**
     * 菜单唯一限定符
     */
    private String menu;

    /**
     * 权限
     */
    private String permission;

    /**
     * 状态；0 禁用 ；1 启用;
     * 参见{@link com.qiyoule.common.core.enums.StatusCommonEnum}
     */
    private Integer status;

    /**
     * 排序值。默认为0
     */
    private Integer sort;

    /**
     * 数据标记；如：菜单，按钮
     */
    private String dataMark;

    /**
     * 数据分组
     */
    private String dataGroup;

    /**
     * 创建时间
     */
    private LocalDateTime createdTime;

    /**
     * 创建者编码
     */
    private String creatorId;

    /**
     * 创建者
     */
    private String creatorName;

}
