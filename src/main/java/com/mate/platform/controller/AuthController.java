package com.mate.platform.controller;

import com.mate.platform.common.Result;
import com.mate.platform.model.dto.LoginDTO;
import com.mate.platform.model.dto.RegisterDTO;
import com.mate.platform.service.ISysUserService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
@Tag(name = "认证管理模块", description = "包含用户登录与注册接口") // Swagger 分组标签
public class AuthController {

    @Autowired
    private ISysUserService sysUserService;

    @PostMapping("/login")
    @Operation(summary = "用户登录接口", description = "传入账号和密码，验证成功后返回 JWT Token") // Swagger 接口描述
    public Result<String> login(@RequestBody LoginDTO loginDTO) {
        try {
            // 调用 Service 层登录逻辑，获取极速响应的 Token
            String token = sysUserService.login(loginDTO);
            return Result.success(token);
        } catch (Exception e) {
            // 如果 Service 层抛出异常（如密码错误），在这里捕获并返回给前端
            return Result.error(e.getMessage());
        }
    }

    @PostMapping("/register")
    @Operation(summary = "用户注册接口", description = "新教师或组长注册账号，并分配基础权限")
    public Result<Void> register(@RequestBody RegisterDTO registerDTO) {
        try {
            // 调用 Service 层注册逻辑
            sysUserService.register(registerDTO);
            return Result.success();
        } catch (Exception e) {
            return Result.error(e.getMessage());
        }
    }
}