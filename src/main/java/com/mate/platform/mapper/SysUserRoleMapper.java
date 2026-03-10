package com.mate.platform.mapper;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

@Mapper
public interface SysUserRoleMapper {

    /**
     * 【注册】绑定用户和角色的关联关系
     */
    int insertUserRole(@Param("userId") Long userId, @Param("roleId") Long roleId);
}