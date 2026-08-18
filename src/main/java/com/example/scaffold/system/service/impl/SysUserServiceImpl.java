package com.example.scaffold.system.service.impl;

import com.example.scaffold.common.constant.Constants;
import com.example.scaffold.common.constant.UserConstants;
import com.example.scaffold.common.enums.BizCode;
import com.example.scaffold.common.exception.BizException;
import com.example.scaffold.system.domain.SysUser;
import com.example.scaffold.system.mapper.SysUserMapper;
import com.example.scaffold.system.service.ISysUserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import java.util.List;

/**
 * 用户 Service 实现
 */
@Service
public class SysUserServiceImpl implements ISysUserService {

    @Autowired
    private SysUserMapper userMapper;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Override
    public SysUser selectByUserName(String userName) {
        return userMapper.selectByUserName(userName);
    }

    @Override
    public SysUser selectById(Long userId) {
        SysUser user = userMapper.selectById(userId);
        if (user == null) {
            throw new BizException(BizCode.USER_NOT_EXIST);
        }
        return user;
    }

    @Override
    public List<SysUser> selectList(SysUser user) {
        return userMapper.selectList(user);
    }

    @Override
    public int insertUser(SysUser user) {
        if (!checkUserNameUnique(user)) {
            throw new BizException(BizCode.USER_ALREADY_EXIST);
        }
        user.setPassword(passwordEncoder.encode(user.getPassword()));
        if (!StringUtils.hasText(user.getStatus())) {
            user.setStatus(Constants.NORMAL);
        }
        return userMapper.insertUser(user);
    }

    @Override
    public int updateUser(SysUser user) {
        return userMapper.updateUser(user);
    }

    @Override
    public int deleteUserById(Long userId) {
        if (userId != null && userId == 1L) {
            throw new BizException(BizCode.FAIL.code(), "不允许删除超级管理员");
        }
        return userMapper.deleteUserById(userId);
    }

    @Override
    public boolean checkUserNameUnique(SysUser user) {
        Long userId = user.getUserId() == null ? -1L : user.getUserId();
        int count = userMapper.checkUserNameUnique(user.getUserName());
        return count == 0;
    }

    @Override
    public int resetPassword(Long userId, String password) {
        return userMapper.resetPassword(userId, passwordEncoder.encode(password));
    }

    @Override
    public int updateUserStatus(Long userId, String status) {
        return userMapper.updateUserStatus(userId, status);
    }

    @Override
    public String registerUser(SysUser user) {
        String msg = "";
        if (!checkUserNameUnique(user)) {
            msg = "注册失败，用户名'" + user.getUserName() + "'已存在";
        } else {
            user.setPassword(passwordEncoder.encode(user.getPassword()));
            user.setStatus(Constants.NORMAL);
            int rows = userMapper.insertUser(user);
            if (rows == 0) {
                msg = "注册失败，请联系管理员";
            }
        }
        return msg;
    }
}
