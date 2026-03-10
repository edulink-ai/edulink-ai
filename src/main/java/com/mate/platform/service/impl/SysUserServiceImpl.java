package com.mate.platform.service.impl;

import com.mate.platform.common.exception.BusinessException;
import com.mate.platform.entity.SysUser;
import com.mate.platform.mapper.SysRoleMapper;
import com.mate.platform.mapper.SysUserMapper;
import com.mate.platform.mapper.SysUserRoleMapper;
import com.mate.platform.model.dto.LoginDTO;
import com.mate.platform.model.dto.RegisterDTO;
import com.mate.platform.service.ISysUserService;
import com.mate.platform.utils.JwtUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class SysUserServiceImpl implements ISysUserService {

    @Autowired
    private SysUserMapper sysUserMapper;
    @Autowired
    private SysRoleMapper sysRoleMapper;
    @Autowired
    private SysUserRoleMapper sysUserRoleMapper;
    @Autowired
    private PasswordEncoder passwordEncoder;
    @Autowired
    private JwtUtils jwtUtils;

    @Override
    public String login(LoginDTO loginDTO) {
        // 1. 极速查询：只拉取必要的认证字段
        SysUser user = sysUserMapper.selectUserForAuth(loginDTO.getUsername());

        // 2. 存在性及状态拦截
        if (user == null) {
            throw new BusinessException("账号或密码错误");
        }
        if (user.getStatus() == 0) {
            throw new BusinessException("该账号已被停用，请联系管理员");
        }

        // 3. 🛡 核心安全：BCrypt 密码比对
        if (!passwordEncoder.matches(loginDTO.getPassword(), user.getPassword())) {
            throw new BusinessException("账号或密码错误");
        }

        // 4. 查询该用户的角色标识
        String roleKey = sysRoleMapper.selectRoleKeyByUserId(user.getId());
        if (roleKey == null) {
            throw new BusinessException("该账号尚未分配系统角色，拒绝访问");
        }

        // 5. 生成并返回真实的 JWT
        return jwtUtils.generateToken(user.getId(), user.getUsername(), user.getGroupId(), roleKey);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void register(RegisterDTO registerDTO) {
        // 1. 校验用户名是否已存在
        Integer exists = sysUserMapper.checkUsernameExists(registerDTO.getUsername());
        if (exists != null && exists == 1) {
            throw new BusinessException("用户名已存在，请更换"); //
        }

        // 2. 校验角色标识并取出 Role ID
        Long roleId = sysRoleMapper.selectIdByRoleKey(registerDTO.getRoleKey());
        if (roleId == null) {
            throw new BusinessException("非法的注册角色标识"); //
        }

        // 3. 构建实体并插入数据库
        SysUser newUser = new SysUser();
        newUser.setUsername(registerDTO.getUsername());
        newUser.setPassword(passwordEncoder.encode(registerDTO.getPassword()));
        newUser.setRealName(registerDTO.getRealName());
        newUser.setGroupId(registerDTO.getGroupId());
        newUser.setStatus(1);

        sysUserMapper.insertUser(newUser);

        // 4. 插入角色关联表 (发牌)
        sysUserRoleMapper.insertUserRole(newUser.getId(), roleId);
    }
}