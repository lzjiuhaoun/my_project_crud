package com.example.scaffold.system.service;

import com.example.scaffold.system.domain.RouterVo;
import com.example.scaffold.system.domain.SysMenu;

import java.util.List;
import java.util.Set;

/**
 * 菜单 Service 接口
 */
public interface ISysMenuService {

    SysMenu selectById(Long menuId);

    List<SysMenu> selectList(SysMenu menu);

    List<SysMenu> selectMenuTreeByUserId(Long userId);

    List<SysMenu> selectMenuTreeAll();

    Set<String> selectPermsByUserId(Long userId);

    List<SysMenu> selectMenusByRoleId(Long roleId);

    List<RouterVo> buildMenus(List<SysMenu> menus);

    int insertMenu(SysMenu menu);

    int updateMenu(SysMenu menu);

    int deleteMenuById(Long menuId);

    boolean checkMenuNameUnique(SysMenu menu);
}
