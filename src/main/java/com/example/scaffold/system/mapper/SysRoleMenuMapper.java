package com.example.scaffold.system.mapper;

import com.example.scaffold.system.domain.SysRole;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 角色菜单关联 Mapper（sys_role_menu）
 */
@Mapper
public interface SysRoleMenuMapper {

    int insertRoleMenu(@Param("roleId") Long roleId, @Param("menuId") Long menuId);

    int deleteRoleMenusByRoleId(@Param("roleId") Long roleId);

    int batchInsertRoleMenu(@Param("roleId") Long roleId, @Param("menuIds") List<Long> menuIds);
}
