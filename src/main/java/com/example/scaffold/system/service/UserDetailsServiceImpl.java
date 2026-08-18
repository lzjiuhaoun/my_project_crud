package com.example.scaffold.system.service;

import com.example.scaffold.security.LoginUser;
import com.example.scaffold.system.domain.SysUser;
import com.example.scaffold.system.mapper.SysUserMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.HashSet;
import java.util.Set;

/**
 * Spring Security UserDetailsService 实现
 */
@Service
public class UserDetailsServiceImpl implements UserDetailsService {

    @Autowired
    private SysUserMapper userMapper;

    @Autowired
    private ISysMenuService menuService;

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        SysUser user = userMapper.selectByUserName(username);
        if (user == null) {
            throw new UsernameNotFoundException("用户不存在: " + username);
        }
        if ("1".equals(user.getStatus())) {
            throw new UsernameNotFoundException("用户已被停用: " + username);
        }
        Set<String> permissions;
        if (user.getUserId() != null && user.getUserId() == 1L) {
            permissions = new HashSet<>();
            permissions.add("*:*:*");
        } else {
            permissions = menuService.selectPermsByUserId(user.getUserId());
        }
        return new LoginUser(user, permissions);
    }
}
