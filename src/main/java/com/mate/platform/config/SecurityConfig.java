package com.mate.platform.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

/**
 * 安全配置类
 */
@Configuration
@EnableWebSecurity
public class SecurityConfig {

    /**
     * 将 BCrypt 密码加密器注入 Spring 容器，供 Service 层使用
     */
    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    /**
     * 配置安全拦截链路
     */
    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
                // 1. 禁用 CSRF (因为我们使用 JWT 进行无状态验证，不需要防范跨站请求伪造)
                .csrf(AbstractHttpConfigurer::disable)
                // 2. 禁用 Session (拥抱无状态，提升并发能力)
                .sessionManagement(session -> session.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
                // 3. 配置接口访问权限
                .authorizeHttpRequests(auth -> auth
                        .requestMatchers("/auth/**").permitAll() // 登录注册接口直接放行
                        .requestMatchers("/swagger-ui/**", "/v3/api-docs/**").permitAll() // Swagger 文档放行
                        .anyRequest().authenticated() // 其他所有接口都需要携带 Token 验证
                );

        return http.build();
    }
}