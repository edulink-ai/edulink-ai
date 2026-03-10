package com.mate.platform.entity;

import lombok.Data;
import java.io.Serializable;

/**
 * 用户和角色关联表
 * 实现用户与角色的多对多映射
 */
@Data
public class SysUserRole implements Serializable {
    private static final long serialVersionUID = 1L;

    /** 用户ID */
    private Long userId;
    /** 角色ID */
    private Long roleId;
}