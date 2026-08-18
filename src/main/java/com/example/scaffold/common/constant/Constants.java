package com.example.scaffold.common.constant;

/**
 * 系统通用常量
 */
public interface Constants {

    /** UTF-8 字符集 */
    String UTF_8 = "UTF-8";

    /** 通用状态 - 正常 */
    String NORMAL = "0";

    /** 通用状态 - 停用 */
    String DISABLE = "1";

    /** 是否删除 - 未删除 */
    String UN_DELETED = "0";

    /** 是否删除 - 已删除 */
    String DELETED = "2";

    /** 超级管理员角色ID */
    Long SUPER_ADMIN_ID = 1L;

    /** Redis 用户Token前缀 */
    String REDIS_TOKEN_PREFIX = "login_tokens:";

    /** Redis 登录用户Key前缀 */
    String REDIS_LOGIN_USER_KEY = "login_user:";

    /** Redis 验证码前缀 */
    String REDIS_CAPTCHA_PREFIX = "captcha:";
}
