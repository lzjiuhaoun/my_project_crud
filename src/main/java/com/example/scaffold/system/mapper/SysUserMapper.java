package com.example.scaffold.system.mapper;

import com.example.scaffold.system.domain.SysUser;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 用户 Mapper
 */
@Mapper
public interface SysUserMapper {

    SysUser selectByUserName(@Param("userName") String userName);

    SysUser selectById(@Param("userId") Long userId);

    List<SysUser> selectList(SysUser user);

    int insertUser(SysUser user);

    int updateUser(SysUser user);

    int deleteUserById(@Param("userId") Long userId);

    int checkUserNameUnique(@Param("userName") String userName);

    int resetPassword(@Param("userId") Long userId, @Param("password") String password);

    int updateUserStatus(@Param("userId") Long userId, @Param("status") String status);
}
