package com.example.scaffold.system.mapper;

import com.example.scaffold.system.domain.SysUser;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 用户角色关联 Mapper（sys_user_role）
 */
@Mapper
public interface SysUserRoleMapper {

    int insertUserRole(@Param("userId") Long userId, @Param("roleId") Long roleId);

    int deleteUserRolesByUserId(@Param("userId") Long userId);

    int deleteUserRolesByRoleId(@Param("roleId") Long roleId);

    int batchInsertUserRole(@Param("userId") Long userId, @Param("roleIds") List<Long> roleIds);
}
