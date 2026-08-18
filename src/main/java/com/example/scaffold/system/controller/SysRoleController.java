package com.example.scaffold.system.controller;

import com.example.scaffold.common.api.PageResult;
import com.example.scaffold.common.api.R;
import com.example.scaffold.system.domain.SysRole;
import com.example.scaffold.system.service.ISysRoleService;
import com.github.pagehelper.PageHelper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 角色管理控制器
 */
@RestController
@RequestMapping("/system/role")
public class SysRoleController {

    @Autowired
    private ISysRoleService roleService;

    /**
     * 角色列表（分页）
     */
    @PreAuthorize("@ss.hasPermi('system:role:list')")
    @GetMapping("/list")
    public R<PageResult<SysRole>> list(SysRole role,
                                      @RequestParam(defaultValue = "1") int pageNum,
                                      @RequestParam(defaultValue = "10") int pageSize) {
        PageHelper.startPage(pageNum, pageSize);
        List<SysRole> list = roleService.selectList(role);
        return R.ok(new PageResult<>(list));
    }

    /**
     * 根据ID获取角色详情
     */
    @PreAuthorize("@ss.hasPermi('system:role:query')")
    @GetMapping("/{roleId}")
    public R<SysRole> getInfo(@PathVariable Long roleId) {
        return R.ok(roleService.selectById(roleId));
    }

    /**
     * 新增角色
     */
    @PreAuthorize("@ss.hasPermi('system:role:add')")
    @PostMapping
    public R<Void> add(@RequestBody SysRole role) {
        roleService.insertRole(role);
        return R.ok();
    }

    /**
     * 修改角色
     */
    @PreAuthorize("@ss.hasPermi('system:role:edit')")
    @PutMapping
    public R<Void> edit(@RequestBody SysRole role) {
        roleService.updateRole(role);
        return R.ok();
    }

    /**
     * 删除角色
     */
    @PreAuthorize("@ss.hasPermi('system:role:remove')")
    @DeleteMapping("/{roleId}")
    public R<Void> remove(@PathVariable Long roleId) {
        roleService.deleteRoleById(roleId);
        return R.ok();
    }

    /**
     * 修改角色状态
     */
    @PreAuthorize("@ss.hasPermi('system:role:edit')")
    @PutMapping("/changeStatus")
    public R<Void> changeStatus(@RequestParam Long roleId, @RequestParam String status) {
        roleService.updateRoleStatus(roleId, status);
        return R.ok();
    }

    /**
     * 分配角色菜单
     */
    @PreAuthorize("@ss.hasPermi('system:role:edit')")
    @PutMapping("/assignMenus")
    public R<Void> assignMenus(@RequestParam Long roleId, @RequestBody List<Long> menuIds) {
        roleService.assignRoleMenus(roleId, menuIds);
        return R.ok();
    }

    /**
     * 获取用户拥有的角色列表
     */
    @PreAuthorize("@ss.hasPermi('system:role:query')")
    @GetMapping("/user/{userId}")
    public R<List<SysRole>> getRolesByUserId(@PathVariable Long userId) {
        return R.ok(roleService.selectRolesByUserId(userId));
    }
}
