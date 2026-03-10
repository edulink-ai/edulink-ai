package com.mate.platform.mapper;

import com.mate.platform.entity.SysUser;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Options;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

@Mapper
public interface SysUserMapper {

    /**
     * 1.【登录校验】根据用户名查询用户核心信息
     */
    @Select("SELECT id, username, password, group_id, status FROM sys_user WHERE username = #{username} LIMIT 1")
    SysUser selectUserForAuth(@Param("username") String username);

    /**
     * 2.【注册校验】校验用户名是否存在
     */
    @Select("SELECT 1 FROM sys_user WHERE username = #{username} LIMIT 1")
    Integer checkUsernameExists(@Param("username") String username);

    /**
     * 3.【注册插入】插入新用户并回填 ID
     */
    @Insert("INSERT INTO sys_user(username, password, real_name, group_id, status, create_time) " +
            "VALUES(#{username}, #{password}, #{realName}, #{groupId}, 1, NOW())")
    @Options(useGeneratedKeys = true, keyProperty = "id", keyColumn = "id")
    int insertUser(SysUser sysUser);
}