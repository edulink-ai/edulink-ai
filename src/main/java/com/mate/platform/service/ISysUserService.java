package com.mate.platform.service;

import com.mate.platform.model.dto.LoginDTO;
import com.mate.platform.model.dto.RegisterDTO;

public interface ISysUserService {

    /**
     * 用户登录
     * @param loginDTO 包含账号密码
     * @return 返回生成的 JWT Token
     */
    String login(LoginDTO loginDTO);

    /**
     * 用户注册
     * @param registerDTO 包含注册信息及身份标识
     */
    void register(RegisterDTO registerDTO);
}