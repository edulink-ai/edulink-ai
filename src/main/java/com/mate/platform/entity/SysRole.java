package com.mate.platform.entity;

import lombok.Data;
import java.io.Serializable;
import java.util.Date;

/**
 * 角色实体类
 * 定义系统内的身份层级（如：组长、普通教师）
 */
@Data
public class SysRole implements Serializable {
    private static final long serialVersionUID = 1L;

    /** 角色ID */
    private Long id;
    /** 角色名称（如：教程组组长） */
    private String roleName;
    /** 角色权限字符串（如：LEADER, TEACHER），用于安全校验 */
    private String roleKey;
    /** 角色状态（1正常 0停用） */
    private Integer status;
    /** 创建时间 */
    private Date createTime;
    /** 更新时间 */
    private Date updateTime;
    /** 逻辑删除标识（0未删除 1已删除） */
    private Integer isDeleted;
}