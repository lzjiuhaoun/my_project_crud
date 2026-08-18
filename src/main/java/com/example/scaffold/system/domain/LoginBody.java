package com.example.scaffold.system.domain;

import lombok.Data;

import java.io.Serializable;

/**
 * 登录请求体
 */
@Data
public class LoginBody implements Serializable {

    private static final long serialVersionUID = 1L;

    /** 用户名 */
    private String username;

    /** 密码 */
    private String password;

    /** 验证码 */
    private String code;

    /** 验证码唯一标识 */
    private String uuid;
}
