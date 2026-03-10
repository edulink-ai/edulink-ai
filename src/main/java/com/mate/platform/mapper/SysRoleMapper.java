package com.mate.platform.mapper;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

@Mapper
public interface SysRoleMapper {

    /**
     * 【注册】根据角色标识(如 LEADER) 获取角色表的 ID
     */
    Long selectIdByRoleKey(@Param("roleKey") String roleKey);

    /**
     * 【登录】根据用户ID查询其拥有的角色标识 (用于放入 JWT)
     */
    String selectRoleKeyByUserId(@Param("userId") Long userId);
}