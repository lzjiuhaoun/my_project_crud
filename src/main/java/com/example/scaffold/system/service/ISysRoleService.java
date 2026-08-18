package com.example.scaffold.system.service;

import com.example.scaffold.system.domain.SysRole;

import java.util.List;
import java.util.Set;

/**
 * 角色 Service 接口
 */
public interface ISysRoleService {

    SysRole selectById(Long roleId);

    List<SysRole> selectList(SysRole role);

    List<SysRole> selectRolesByUserId(Long userId);

    Set<String> selectRoleKeysByUserId(Long userId);

    int insertRole(SysRole role);

    int updateRole(SysRole role);

    int deleteRoleById(Long roleId);

    boolean checkRoleNameUnique(SysRole role);

    boolean checkRoleKeyUnique(SysRole role);

    int updateRoleStatus(Long roleId, String status);

    void assignRoleMenus(Long roleId, List<Long> menuIds);
}
