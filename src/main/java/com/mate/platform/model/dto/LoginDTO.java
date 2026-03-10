package com.mate.platform.model.dto;

import lombok.Data;
import java.io.Serializable;

/**
 * 登录请求参数对象
 */
@Data
public class LoginDTO implements Serializable {
    private static final long serialVersionUID = 1L;

    /** 登录账号 */
    private String username;

    /** 密码 */
    private String password;
}