package com.example.scaffold.framework;

import com.example.scaffold.security.LoginUser;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;

/**
 * 权限校验工具
 * <p>
 * 在 SpEL 中使用方式: {@code @ss.hasPermi('system:user:list')}
 */
@Component("ss")
public class PermissionService {

    /** 所有权限 */
    private static final String ALL_PERMISSION = "*:*:*";

    /**
     * 判断当前用户是否拥有指定权限
     */
    public boolean hasPermi(String permission) {
        if (permission == null || permission.isEmpty()) {
            return false;
        }
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        if (authentication == null) {
            return false;
        }
        LoginUser loginUser = (LoginUser) authentication.getPrincipal();
        if (loginUser.getPermissions() == null || loginUser.getPermissions().isEmpty()) {
            return false;
        }
        return loginUser.getPermissions().contains(ALL_PERMISSION) || loginUser.getPermissions().contains(permission);
    }

    /**
     * 判断当前用户是否为管理员
     */
    public boolean isAdmin() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        if (authentication == null) {
            return false;
        }
        LoginUser loginUser = (LoginUser) authentication.getPrincipal();
        return loginUser.getUser().getUserId() != null && loginUser.getUser().getUserId() == 1L;
    }
}
