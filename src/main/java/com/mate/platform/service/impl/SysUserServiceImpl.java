package com.mate.platform.service.impl;

import com.mate.platform.entity.SysUser;
import com.mate.platform.mapper.SysRoleMapper;
import com.mate.platform.mapper.SysUserMapper;
import com.mate.platform.mapper.SysUserRoleMapper;
import com.mate.platform.model.dto.LoginDTO;
import com.mate.platform.model.dto.RegisterDTO;
import com.mate.platform.service.ISysUserService;
import org.springframework.beans.factory.annotation.Autowired;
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

    // TODO: 后续引入 JwtUtils
    // @Autowired
    // private JwtUtils jwtUtils;

    @Override
    public String login(LoginDTO loginDTO) {
        // 1. 极速查询：只拉取必要的几个字段
        SysUser user = sysUserMapper.selectUserForAuth(loginDTO.getUsername());

        // 2. 存在性及状态拦截
        if (user == null) {
            throw new RuntimeException("账号或密码错误"); // 模糊提示，防止恶意试探账号
        }
        if (user.getStatus() == 0) {
            throw new RuntimeException("该账号已被停用，请联系管理员");
        }

        // 3. 密码比对（⚠️ 生产环境必须替换为 BCrypt 加密比对，此处为了让你先跑通流程用明文）
        if (!user.getPassword().equals(loginDTO.getPassword())) {
            throw new RuntimeException("账号或密码错误");
        }

        // 4. 查询该用户的角色标识 (LEADER / TEACHER)
        String roleKey = sysRoleMapper.selectRoleKeyByUserId(user.getId());
        if (roleKey == null) {
            throw new RuntimeException("该账号尚未分配系统角色，拒绝访问");
        }

        // 5. 生成并返回 JWT (包含 userId, groupId 和 roleKey)
        // return jwtUtils.generateToken(user.getId(), user.getGroupId(), roleKey);
        return "mock-jwt-token-for-" + user.getUsername() + "-" + roleKey;
    }

    @Override
    @Transactional(rollbackFor = Exception.class) // 开启事务：报错立刻回滚，保证数据一致性
    public void register(RegisterDTO registerDTO) {
        // 1. 校验用户名是否已存在 (防重)
        SysUser existUser = sysUserMapper.selectUserForAuth(registerDTO.getUsername());
        if (existUser != null) {
            throw new RuntimeException("用户名已存在，请更换");
        }

        // 2. 校验前端传来的角色标识是否合法，并取出真实 Role ID
        Long roleId = sysRoleMapper.selectIdByRoleKey(registerDTO.getRoleKey());
        if (roleId == null) {
            throw new RuntimeException("非法的注册角色标识");
        }

        // 3. 构建用户实体并插入数据库
        SysUser newUser = new SysUser();
        newUser.setUsername(registerDTO.getUsername());
        newUser.setPassword(registerDTO.getPassword()); // ⚠️ TODO: 后期这里需要 encoder.encode(密码)
        newUser.setRealName(registerDTO.getRealName());
        newUser.setGroupId(registerDTO.getGroupId());
        // 插入用户，执行后 newUser.getId() 会被 MyBatis 自动赋上生成的 ID
        sysUserMapper.insertUser(newUser);

        // 4. 插入角色关联表 (发牌)
        sysUserRoleMapper.insertUserRole(newUser.getId(), roleId);
    }
}