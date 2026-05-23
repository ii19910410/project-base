package com.qiyoule.auth.domain.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import java.io.Serializable;
import lombok.Data;
import lombok.experimental.Accessors;

/**
*
* @author: auth
* @date: 2022-12-12
*/
@Data
@Accessors(chain = true)
public class RoleMenuPermissionRelation implements Serializable {

    private static final long serialVersionUID = 1L;

    @TableId(value = "id", type = IdType.AUTO)
    private Integer id;

    /**
     * 角色编码
     */
    private String roleUid;

    /**
     * 菜单编码
     */
    private String menuPermissionUid;

}
