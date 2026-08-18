package com.example.scaffold.system.service.impl;

import com.example.scaffold.common.constant.Constants;
import com.example.scaffold.common.enums.BizCode;
import com.example.scaffold.common.exception.BizException;
import com.example.scaffold.system.domain.MetaVo;
import com.example.scaffold.system.domain.RouterVo;
import com.example.scaffold.system.domain.SysMenu;
import com.example.scaffold.system.mapper.SysMenuMapper;
import com.example.scaffold.system.service.ISysMenuService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import java.util.*;
import java.util.stream.Collectors;

/**
 * 菜单 Service 实现
 */
@Service
public class SysMenuServiceImpl implements ISysMenuService {

    @Autowired
    private SysMenuMapper menuMapper;

    @Override
    public SysMenu selectById(Long menuId) {
        SysMenu menu = menuMapper.selectById(menuId);
        if (menu == null) {
            throw new BizException(BizCode.MENU_NOT_EXIST);
        }
        return menu;
    }

    @Override
    public List<SysMenu> selectList(SysMenu menu) {
        return menuMapper.selectList(menu);
    }

    @Override
    public List<SysMenu> selectMenuTreeByUserId(Long userId) {
        List<SysMenu> menus;
        if (userId != null && userId == Constants.SUPER_ADMIN_ID) {
            menus = menuMapper.selectMenuTreeAll();
        } else {
            menus = menuMapper.selectMenuTreeByUserId(userId);
        }
        return getChildPerms(menus, 0L);
    }

    @Override
    public List<SysMenu> selectMenuTreeAll() {
        List<SysMenu> menus = menuMapper.selectMenuTreeAll();
        return getChildPerms(menus, 0L);
    }

    @Override
    public Set<String> selectPermsByUserId(Long userId) {
        List<String> perms = menuMapper.selectPermsByUserId(userId);
        Set<String> permSet = new HashSet<>();
        for (String perm : perms) {
            if (StringUtils.hasText(perm)) {
                permSet.addAll(Arrays.asList(perm.trim().split(",")));
            }
        }
        return permSet;
    }

    @Override
    public List<SysMenu> selectMenusByRoleId(Long roleId) {
        return menuMapper.selectMenusByRoleId(roleId);
    }

    @Override
    public List<RouterVo> buildMenus(List<SysMenu> menus) {
        List<RouterVo> routers = new LinkedList<>();
        for (SysMenu menu : menus) {
            RouterVo router = new RouterVo();
            router.setHidden("1".equals(menu.getVisible()));
            router.setName(getRouterName(menu));
            router.setPath(getRouterPath(menu));
            router.setComponent(getComponent(menu));
            router.setQuery(menu.getQuery());
            router.setRedirect("noRedirect".equals(menu.getPath()) ? null : null);
            boolean menuFrame = isMenuFrame(menu);
            boolean innerLink = isInnerLink(menu);
            MetaVo meta = new MetaVo(
                    menu.getMenuName(),
                    menu.getIcon(),
                    "1".equals(menu.getIsCache()),
                    innerLink ? menu.getPath() : null
            );
            router.setMeta(meta);
            List<SysMenu> children = menu.getChildren();
            if (children != null && !children.isEmpty()) {
                router.setAlwaysShow(true);
                router.setRedirect("noRedirect");
                router.setChildren(buildMenus(children));
            } else if (menuFrame) {
                router.setMeta(null);
                List<RouterVo> childrenList = new ArrayList<>();
                RouterVo child = new RouterVo();
                child.setPath(menu.getPath());
                child.setComponent(menu.getComponent());
                child.setName(StringUtils.capitalize(menu.getPath()));
                child.setMeta(meta);
                child.setQuery(menu.getQuery());
                childrenList.add(child);
                router.setChildren(childrenList);
            }
            routers.add(router);
        }
        return routers;
    }

    @Override
    public int insertMenu(SysMenu menu) {
        if (!checkMenuNameUnique(menu)) {
            throw new BizException(BizCode.MENU_ALREADY_EXIST);
        }
        return menuMapper.insertMenu(menu);
    }

    @Override
    public int updateMenu(SysMenu menu) {
        if (menu.getMenuId().equals(menu.getParentId())) {
            throw new BizException(BizCode.FAIL.code(), "修改菜单失败，上级菜单不能选择自己");
        }
        return menuMapper.updateMenu(menu);
    }

    @Override
    public int deleteMenuById(Long menuId) {
        if (hasChildByMenuId(menuId)) {
            throw new BizException(BizCode.MENU_HAS_CHILDREN);
        }
        return menuMapper.deleteMenuById(menuId);
    }

    @Override
    public boolean checkMenuNameUnique(SysMenu menu) {
        Long menuId = menu.getMenuId() == null ? -1L : menu.getMenuId();
        int count = menuMapper.checkMenuNameUnique(menu.getMenuName(), menu.getParentId());
        return count == 0;
    }

    private boolean hasChildByMenuId(Long menuId) {
        return menuMapper.hasChildByMenuId(menuId) > 0;
    }

    /**
     * 根据父节点的ID获取所有子节点
     */
    private List<SysMenu> getChildPerms(List<SysMenu> list, Long parentId) {
        List<SysMenu> returnList = new ArrayList<>();
        for (SysMenu menu : list) {
            if (parentId.equals(menu.getParentId())) {
                recursionFn(list, menu);
                returnList.add(menu);
            }
        }
        return returnList;
    }

    private void recursionFn(List<SysMenu> list, SysMenu t) {
        List<SysMenu> childList = getChildList(list, t);
        t.setChildren(childList);
        for (SysMenu child : childList) {
            if (hasChild(list, child)) {
                recursionFn(list, child);
            }
        }
    }

    private List<SysMenu> getChildList(List<SysMenu> list, SysMenu t) {
        return list.stream()
                .filter(m -> t.getMenuId().equals(m.getParentId()))
                .collect(Collectors.toList());
    }

    private boolean hasChild(List<SysMenu> list, SysMenu t) {
        return getChildList(list, t).size() > 0;
    }

    private String getRouterName(SysMenu menu) {
        String routerName = menu.getRouteName();
        if (StringUtils.hasText(routerName)) {
            return routerName;
        }
        // 非外链且是一级目录
        if (isMenuFrame(menu)) {
            routerName = StringUtils.capitalize(menu.getPath());
        } else if (isParentView(menu)) {
            routerName = StringUtils.capitalize(menu.getPath());
        }
        return routerName;
    }

    private String getRouterPath(SysMenu menu) {
        String routerPath = menu.getPath();
        // 内链跳转
        if (isInnerLink(menu)) {
            routerPath = "innerLink";
        }
        // 非外链且是一级目录
        if (isMenuFrame(menu)) {
            routerPath = "/";
        }
        return routerPath;
    }

    private String getComponent(SysMenu menu) {
        String component = menu.getComponent();
        if (StringUtils.isEmpty(component)) {
            if (isMenuFrame(menu)) {
                component = "Layout";
            } else if (isParentView(menu)) {
                component = "ParentView";
            }
        }
        return component;
    }

    private boolean isMenuFrame(SysMenu menu) {
        return menu.getParentId() == 0L && "C".equals(menu.getMenuType()) && "1".equals(menu.getIsFrame());
    }

    private boolean isParentView(SysMenu menu) {
        return menu.getParentId() != 0L && "M".equals(menu.getMenuType());
    }

    private boolean isInnerLink(SysMenu menu) {
        return "0".equals(menu.getIsFrame()) && menu.getPath().startsWith("http");
    }
}
