package com.mate.platform.entity;

import lombok.Data;
import java.io.Serializable;

/**
 * 角色和菜单关联表
 * 实现角色与菜单/权限的多对多映射
 */
@Data
public class SysRoleMenu implements Serializable {
    private static final long serialVersionUID = 1L;

    /** 角色ID */
    private Long roleId;
    /** 菜单ID */
    private Long menuId;
}