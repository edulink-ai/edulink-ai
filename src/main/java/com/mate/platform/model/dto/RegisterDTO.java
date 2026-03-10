package com.mate.platform.model.dto;

import lombok.Data;
import java.io.Serializable;

/**
 * 注册请求参数对象
 */
@Data
public class RegisterDTO implements Serializable {
    private static final long serialVersionUID = 1L;

    /** 登录账号 */
    private String username;

    /** 密码 */
    private String password;

    /** 真实姓名 */
    private String realName;

    /** 所属教研组ID (前端让用户选择教研组后传过来) */
    private Long groupId;

    /** 注册身份标识（如传 "LEADER" 代表注册组长，传 "TEACHER" 代表注册教师） */
    private String roleKey;
}