package com.mate.platform.config;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.mate.platform.common.Result;
import com.mate.platform.common.ResultCode;
import com.mate.platform.utils.JwtUtils;
import io.jsonwebtoken.Claims;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;
import org.springframework.util.StringUtils;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
import java.util.Collections;

/**
 * JWT 认证过滤器
 * 拦截所有请求，检查 Header 中的 Token，并把用户信息存入 Spring Security 上下文
 */
@Slf4j
@Component
public class JwtAuthenticationFilter extends OncePerRequestFilter {

    @Autowired
    private JwtUtils jwtUtils;

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain)
            throws ServletException, IOException {

        // 1. 获取请求头中的 Authorization 字段
        String header = request.getHeader("Authorization");

        // 2. 如果没有携带 Token，或者格式不对（标准的 Token 会以 "Bearer " 开头），直接放行
        if (!StringUtils.hasText(header) || !header.startsWith("Bearer ")) {
            filterChain.doFilter(request, response);
            return;
        }

        // 3. 剥去 "Bearer " 前缀，拿到真实的 Token 字符串
        String token = header.substring(7);

        try {
            // 4. 解析 Token（这里如果 Token 过期或者被篡改，会直接抛出 JwtException）
            Claims claims = jwtUtils.parseToken(token);

            // 5. 从 Token 中提取我们之前塞进去的信息
            String username = claims.getSubject();
            String roleKey = claims.get("roleKey", String.class);

            if (username != null && SecurityContextHolder.getContext().getAuthentication() == null) {
                // 6. 将角色封装成 Spring Security 认识的格式 (约定俗成以 ROLE_ 开头)
                SimpleGrantedAuthority authority = new SimpleGrantedAuthority("ROLE_" + roleKey.toUpperCase());

                // 7. 组装认证令牌 (这里把 claims 放进去，方便后续 Controller 里直接拿 userId 等信息)
                UsernamePasswordAuthenticationToken authentication = new UsernamePasswordAuthenticationToken(
                        claims, null, Collections.singletonList(authority));
                SecurityContextHolder.getContext().setAuthentication(authentication);
            }
        } catch (Exception e) {
            log.warn("【JWT 认证失败】: Token 无效或已过期 - {}", e.getMessage());

            //  Result JSON 写回给前端
            response.setContentType("application/json;charset=utf-8");
            response.setStatus(HttpServletResponse.SC_UNAUTHORIZED); // 401 状态码
            Result<Void> errorResult = Result.error(ResultCode.UNAUTHORIZED.getCode(), "Token无效或已过期，请重新登录");

            ObjectMapper mapper = new ObjectMapper();
            response.getWriter().write(mapper.writeValueAsString(errorResult));
            return; // 拦截结束，不再往下走
        }

        // 9. 认证通过，继续执行后面的过滤链和业务逻辑
        filterChain.doFilter(request, response);
    }
}