package com.example.scaffold.system.mapper;

import com.example.scaffold.system.domain.SysRole;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 角色 Mapper
 */
@Mapper
public interface SysRoleMapper {

    SysRole selectById(@Param("roleId") Long roleId);

    List<SysRole> selectList(SysRole role);

    List<SysRole> selectRolesByUserId(@Param("userId") Long userId);

    int insertRole(SysRole role);

    int updateRole(SysRole role);

    int deleteRoleById(@Param("roleId") Long roleId);

    int checkRoleNameUnique(@Param("roleName") String roleName);

    int checkRoleKeyUnique(@Param("roleKey") String roleKey);
}
