package com.mate.platform.entity;

import lombok.Data;
import java.io.Serializable;
import java.util.Date;

/**
 * 教研组实体类
 * 用于管理学校内的不同教学团队，实现RAG知识库的数据隔离
 */
@Data
public class SysGroup implements Serializable {
    private static final long serialVersionUID = 1L;

    /** 教研组ID */
    private Long id;
    /** 教研组名称（如：计算机基础教研组） */
    private String groupName;
    /** 描述信息 */
    private String description;
    /** 组长负责人ID (关联 sys_user.id) */
    private Long leaderId;
    /** 状态（1正常 0停用） */
    private Integer status;
    /** 创建时间 */
    private Date createTime;
    /** 更新时间 */
    private Date updateTime;
    /** 逻辑删除标识（0未删除 1已删除） */
    private Integer isDeleted;
}