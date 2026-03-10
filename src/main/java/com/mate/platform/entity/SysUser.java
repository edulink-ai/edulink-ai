package com.mate.platform.entity;

import lombok.Data;
import java.io.Serializable;
import java.util.Date;

/**
 * 用户实体类
 * 存储教师和组长的账号信息
 */
@Data
public class SysUser implements Serializable {
    private static final long serialVersionUID = 1L;

    /** 用户ID */
    private Long id;
    /** 登录账号 */
    private String username;
    /** 密码（密文存储） */
    private String password;
    /** 用户真实姓名 */
    private String realName;
    /** 头像地址 */
    private String avatar;
    /** 用户邮箱 */
    private String email;
    /** 手机号码 */
    private String phone;
    /** 所属教研组ID（核心数据隔离字段） */
    private Long groupId;
    /** 帐号状态（1正常 0停用） */
    private Integer status;
    /** 最后登录时间 */
    private Date lastLoginTime;
    /** 创建时间 */
    private Date createTime;
    /** 更新时间 */
    private Date updateTime;
    /** 逻辑删除标识（0未删除 1已删除） */
    private Integer isDeleted;
}