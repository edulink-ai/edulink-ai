package com.mate.platform.mapper;

import com.mate.platform.entity.SysUser;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

@Mapper
public interface SysUserMapper {

    /**
     * 【登录/注册校验】根据用户名查询用户核心信息
     * 响应优化：只查必要的认证字段，不查全表
     * * @param username 前端传入的账号
     * @return 用户实体 (仅包含 id, username, password, group_id, status)
     */
    @Select("SELECT 1 FROM sys_user WHERE username = #{username} LIMIT 1")
    SysUser selectUserForAuth(@Param("username") String username);

    /**
     * 【注册】插入新用户
     * * @param sysUser 新用户信息
     * @return 影响行数 (并将数据库生成的自增ID回填到 sysUser.id 中)
     */
    @Insert("INSERT INTO sys_user(username, password, status, create_time) " +
            "VALUES(#{username}, #{password}, 1, NOW())")
    int insertUser(SysUser sysUser);
}