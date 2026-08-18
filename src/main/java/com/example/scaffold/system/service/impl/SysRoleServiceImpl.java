package com.example.scaffold.system.service.impl;

import com.example.scaffold.common.enums.BizCode;
import com.example.scaffold.common.exception.BizException;
import com.example.scaffold.system.domain.SysRole;
import com.example.scaffold.system.mapper.SysRoleMapper;
import com.example.scaffold.system.mapper.SysRoleMenuMapper;
import com.example.scaffold.system.mapper.SysUserRoleMapper;
import com.example.scaffold.system.service.ISysRoleService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.*;

/**
 * 角色 Service 实现
 */
@Service
public class SysRoleServiceImpl implements ISysRoleService {

    @Autowired
    private SysRoleMapper roleMapper;

    @Autowired
    private SysRoleMenuMapper roleMenuMapper;

    @Autowired
    private SysUserRoleMapper userRoleMapper;

    @Override
    public SysRole selectById(Long roleId) {
        SysRole role = roleMapper.selectById(roleId);
        if (role == null) {
            throw new BizException(BizCode.ROLE_NOT_EXIST);
        }
        return role;
    }

    @Override
    public List<SysRole> selectList(SysRole role) {
        return roleMapper.selectList(role);
    }

    @Override
    public List<SysRole> selectRolesByUserId(Long userId) {
        return roleMapper.selectRolesByUserId(userId);
    }

    @Override
    public Set<String> selectRoleKeysByUserId(Long userId) {
        List<SysRole> roles = roleMapper.selectRolesByUserId(userId);
        Set<String> roleKeys = new HashSet<>();
        for (SysRole role : roles) {
            if ("0".equals(role.getStatus())) {
                roleKeys.add(role.getRoleKey());
            }
        }
        return roleKeys;
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public int insertRole(SysRole role) {
        if (!checkRoleNameUnique(role)) {
            throw new BizException(BizCode.ROLE_ALREADY_EXIST);
        }
        if (!checkRoleKeyUnique(role)) {
            throw new BizException(BizCode.ROLE_ALREADY_EXIST);
        }
        roleMapper.insertRole(role);
        insertRoleMenu(role);
        return 1;
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public int updateRole(SysRole role) {
        SysRole existing = roleMapper.selectById(role.getRoleId());
        if (existing == null) {
            throw new BizException(BizCode.ROLE_NOT_EXIST);
        }
        roleMapper.updateRole(role);
        roleMenuMapper.deleteRoleMenusByRoleId(role.getRoleId());
        insertRoleMenu(role);
        return 1;
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public int deleteRoleById(Long roleId) {
        if (roleId != null && roleId == 1L) {
            throw new BizException(BizCode.FAIL.code(), "不允许删除超级管理员角色");
        }
        roleMapper.deleteRoleById(roleId);
        roleMenuMapper.deleteRoleMenusByRoleId(roleId);
        userRoleMapper.deleteUserRolesByRoleId(roleId);
        return 1;
    }

    @Override
    public boolean checkRoleNameUnique(SysRole role) {
        Long roleId = role.getRoleId() == null ? -1L : role.getRoleId();
        int count = roleMapper.checkRoleNameUnique(role.getRoleName());
        return count == 0;
    }

    @Override
    public boolean checkRoleKeyUnique(SysRole role) {
        Long roleId = role.getRoleId() == null ? -1L : role.getRoleId();
        int count = roleMapper.checkRoleKeyUnique(role.getRoleKey());
        return count == 0;
    }

    @Override
    public int updateRoleStatus(Long roleId, String status) {
        SysRole role = new SysRole();
        role.setRoleId(roleId);
        role.setStatus(status);
        return roleMapper.updateRole(role);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void assignRoleMenus(Long roleId, List<Long> menuIds) {
        roleMenuMapper.deleteRoleMenusByRoleId(roleId);
        if (menuIds != null && !menuIds.isEmpty()) {
            roleMenuMapper.batchInsertRoleMenu(roleId, menuIds);
        }
    }

    /**
     * 批量新增角色菜单关联
     */
    private void insertRoleMenu(SysRole role) {
        if (role.getMenuIds() != null && !role.getMenuIds().isEmpty()) {
            roleMenuMapper.batchInsertRoleMenu(role.getRoleId(), role.getMenuIds());
        }
    }
}
