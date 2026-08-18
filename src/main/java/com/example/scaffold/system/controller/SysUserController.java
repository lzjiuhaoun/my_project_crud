package com.example.scaffold.system.controller;

import com.example.scaffold.common.api.PageResult;
import com.example.scaffold.common.api.R;
import com.example.scaffold.system.domain.SysUser;
import com.example.scaffold.system.service.ISysUserService;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 用户管理控制器
 */
@RestController
@RequestMapping("/system/user")
public class SysUserController {

    @Autowired
    private ISysUserService userService;

    /**
     * 用户列表（分页）
     */
    @PreAuthorize("@ss.hasPermi('system:user:list')")
    @GetMapping("/list")
    public R<PageResult<SysUser>> list(SysUser user,
                                      @RequestParam(defaultValue = "1") int pageNum,
                                      @RequestParam(defaultValue = "10") int pageSize) {
        PageHelper.startPage(pageNum, pageSize);
        List<SysUser> list = userService.selectList(user);
        return R.ok(new PageResult<>(list));
    }

    /**
     * 根据ID获取用户详情
     */
    @PreAuthorize("@ss.hasPermi('system:user:query')")
    @GetMapping("/{userId}")
    public R<SysUser> getInfo(@PathVariable Long userId) {
        return R.ok(userService.selectById(userId));
    }

    /**
     * 新增用户
     */
    @PreAuthorize("@ss.hasPermi('system:user:add')")
    @PostMapping
    public R<Void> add(@RequestBody SysUser user) {
        userService.insertUser(user);
        return R.ok();
    }

    /**
     * 修改用户
     */
    @PreAuthorize("@ss.hasPermi('system:user:edit')")
    @PutMapping
    public R<Void> edit(@RequestBody SysUser user) {
        userService.updateUser(user);
        return R.ok();
    }

    /**
     * 删除用户
     */
    @PreAuthorize("@ss.hasPermi('system:user:remove')")
    @DeleteMapping("/{userId}")
    public R<Void> remove(@PathVariable Long userId) {
        userService.deleteUserById(userId);
        return R.ok();
    }

    /**
     * 重置密码
     */
    @PreAuthorize("@ss.hasPermi('system:user:resetPwd')")
    @PutMapping("/resetPwd")
    public R<Void> resetPwd(@RequestParam Long userId, @RequestParam String password) {
        userService.resetPassword(userId, password);
        return R.ok();
    }

    /**
     * 修改状态
     */
    @PreAuthorize("@ss.hasPermi('system:user:edit')")
    @PutMapping("/changeStatus")
    public R<Void> changeStatus(@RequestParam Long userId, @RequestParam String status) {
        userService.updateUserStatus(userId, status);
        return R.ok();
    }
}
