package com.example.scaffold.system.service;

import com.example.scaffold.system.domain.SysUser;

import java.util.List;

/**
 * 用户 Service 接口
 */
public interface ISysUserService {

    SysUser selectByUserName(String userName);

    SysUser selectById(Long userId);

    List<SysUser> selectList(SysUser user);

    int insertUser(SysUser user);

    int updateUser(SysUser user);

    int deleteUserById(Long userId);

    boolean checkUserNameUnique(SysUser user);

    int resetPassword(Long userId, String password);

    int updateUserStatus(Long userId, String status);

    String registerUser(SysUser user);
}
