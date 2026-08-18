package com.example.scaffold.common.enums;

/**
 * 业务状态码枚举
 */
public enum BizCode {

    SUCCESS(200, "操作成功"),
    FAIL(500, "操作失败"),
    UNAUTHORIZED(401, "未认证或认证已过期"),
    FORBIDDEN(403, "无权限访问"),
    NOT_FOUND(404, "资源不存在"),
    PARAM_ERROR(400, "参数校验错误"),

    USER_NOT_EXIST(1001, "用户不存在"),
    USER_PASSWORD_ERROR(1002, "用户名或密码错误"),
    USER_DISABLED(1003, "用户已被停用"),
    USER_ALREADY_EXIST(1004, "用户已存在"),
    TOKEN_INVALID(1005, "Token无效"),
    TOKEN_EXPIRED(1006, "Token已过期"),

    ROLE_NOT_EXIST(2001, "角色不存在"),
    ROLE_ALREADY_EXIST(2002, "角色已存在"),
    ROLE_IN_USE(2003, "角色已分配，不能删除"),

    MENU_NOT_EXIST(3001, "菜单不存在"),
    MENU_ALREADY_EXIST(3002, "菜单已存在"),
    MENU_HAS_CHILDREN(3003, "存在子菜单，不允许删除");

    private final int code;
    private final String msg;

    BizCode(int code, String msg) {
        this.code = code;
        this.msg = msg;
    }

    public int code() {
        return code;
    }

    public String msg() {
        return msg;
    }
}
