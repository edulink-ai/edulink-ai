package com.mate.platform.entity;

import lombok.Data;
import java.io.Serializable;
import java.util.Date;

/**
 * 菜单权限实体类
 * 动态控制前端侧边栏菜单、按钮可见性以及后端接口权限
 */
@Data
public class SysMenu implements Serializable {
    private static final long serialVersionUID = 1L;

    /** 菜单ID */
    private Long id;
    /** 父菜单ID（0为顶级菜单） */
    private Long parentId;
    /** 菜单名称 */
    private String menuName;
    /** 前端路由地址（如：/course/outline） */
    private String path;
    /** 前端组件路径（如：views/course/index） */
    private String component;
    /** 权限标识（如：course:ppt:create），用于后端接口拦截 */
    private String perms;
    /** 菜单图标 */
    private String icon;
    /** 菜单类型（M目录 C菜单 F按钮） */
    private String menuType;
    /** 显示顺序 */
    private Integer orderNum;
    /** 菜单状态（1正常 0停用） */
    private Integer status;
    /** 创建时间 */
    private Date createTime;
    /** 更新时间 */
    private Date updateTime;
}