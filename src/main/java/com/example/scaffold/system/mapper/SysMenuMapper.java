package com.example.scaffold.system.mapper;

import com.example.scaffold.system.domain.SysMenu;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 菜单 Mapper
 */
@Mapper
public interface SysMenuMapper {

    SysMenu selectById(@Param("menuId") Long menuId);

    List<SysMenu> selectList(SysMenu menu);

    List<SysMenu> selectMenuTreeAll();

    List<SysMenu> selectMenuTreeByUserId(@Param("userId") Long userId);

    List<String> selectPermsByUserId(@Param("userId") Long userId);

    List<SysMenu> selectMenusByRoleId(@Param("roleId") Long roleId);

    int insertMenu(SysMenu menu);

    int updateMenu(SysMenu menu);

    int deleteMenuById(@Param("menuId") Long menuId);

    int hasChildByMenuId(@Param("menuId") Long menuId);

    int checkMenuNameUnique(@Param("menuName") String menuName, @Param("parentId") Long parentId);
}
