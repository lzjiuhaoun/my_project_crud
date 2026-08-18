package com.example.scaffold.system.controller;

import com.example.scaffold.common.api.R;
import com.example.scaffold.system.domain.RouterVo;
import com.example.scaffold.system.domain.SysMenu;
import com.example.scaffold.system.service.ISysMenuService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 菜单管理控制器
 */
@RestController
@RequestMapping("/system/menu")
public class SysMenuController {

    @Autowired
    private ISysMenuService menuService;

    /**
     * 菜单列表
     */
    @PreAuthorize("@ss.hasPermi('system:menu:list')")
    @GetMapping("/list")
    public R<List<SysMenu>> list(SysMenu menu) {
        return R.ok(menuService.selectList(menu));
    }

    /**
     * 根据ID获取菜单详情
     */
    @PreAuthorize("@ss.hasPermi('system:menu:query')")
    @GetMapping("/{menuId}")
    public R<SysMenu> getInfo(@PathVariable Long menuId) {
        return R.ok(menuService.selectById(menuId));
    }

    /**
     * 获取路由信息（前端动态路由）
     */
    @GetMapping("/getRouters")
    public R<List<RouterVo>> getRouters() {
        // 实际项目中从 SecurityContext 获取当前登录用户
        // 这里简化处理，返回全量菜单树
        List<SysMenu> menus = menuService.selectMenuTreeAll();
        return R.ok(menuService.buildMenus(menus));
    }

    /**
     * 新增菜单
     */
    @PreAuthorize("@ss.hasPermi('system:menu:add')")
    @PostMapping
    public R<Void> add(@RequestBody SysMenu menu) {
        menuService.insertMenu(menu);
        return R.ok();
    }

    /**
     * 修改菜单
     */
    @PreAuthorize("@ss.hasPermi('system:menu:edit')")
    @PutMapping
    public R<Void> edit(@RequestBody SysMenu menu) {
        menuService.updateMenu(menu);
        return R.ok();
    }

    /**
     * 删除菜单
     */
    @PreAuthorize("@ss.hasPermi('system:menu:remove')")
    @DeleteMapping("/{menuId}")
    public R<Void> remove(@PathVariable Long menuId) {
        menuService.deleteMenuById(menuId);
        return R.ok();
    }
}
