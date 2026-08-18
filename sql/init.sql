-- =============================================
-- 脚手架数据库初始化脚本
-- =============================================

CREATE DATABASE IF NOT EXISTS scaffold DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci;
USE scaffold;

-- ----------------------------
-- 1. 用户表
-- ----------------------------
DROP TABLE IF EXISTS sys_user;
CREATE TABLE sys_user (
    user_id         BIGINT       NOT NULL AUTO_INCREMENT  COMMENT '用户ID',
    dept_id         BIGINT                                COMMENT '部门ID',
    user_name       VARCHAR(30)  NOT NULL                 COMMENT '用户账号',
    nick_name       VARCHAR(30)  NOT NULL                 COMMENT '用户昵称',
    email           VARCHAR(50)                           COMMENT '邮箱',
    phonenumber     VARCHAR(11)                           COMMENT '手机号',
    sex             CHAR(1)      DEFAULT '0'              COMMENT '性别(0男 1女 2未知)',
    avatar          VARCHAR(100) DEFAULT ''               COMMENT '头像路径',
    password        VARCHAR(100) DEFAULT ''               COMMENT '密码',
    status          CHAR(1)      DEFAULT '0'              COMMENT '状态(0正常 1停用)',
    del_flag        CHAR(1)      DEFAULT '0'              COMMENT '删除标志(0存在 2删除)',
    login_ip        VARCHAR(128) DEFAULT ''              COMMENT '登录IP',
    login_date      DATETIME                              COMMENT '登录时间',
    create_by       VARCHAR(64)  DEFAULT ''               COMMENT '创建者',
    create_time     DATETIME                              COMMENT '创建时间',
    update_by       VARCHAR(64)  DEFAULT ''               COMMENT '更新者',
    update_time     DATETIME                              COMMENT '更新时间',
    remark          VARCHAR(500) DEFAULT NULL             COMMENT '备注',
    PRIMARY KEY (user_id),
    UNIQUE KEY uk_user_name (user_name)
) ENGINE=InnoDB AUTO_INCREMENT=2 DEFAULT CHARSET=utf8mb4 COMMENT='用户表';

-- ----------------------------
-- 2. 角色表
-- ----------------------------
DROP TABLE IF EXISTS sys_role;
CREATE TABLE sys_role (
    role_id             BIGINT       NOT NULL AUTO_INCREMENT  COMMENT '角色ID',
    role_name           VARCHAR(30)  NOT NULL                 COMMENT '角色名称',
    role_key            VARCHAR(100) NOT NULL                 COMMENT '角色权限字符串',
    role_sort           INT          NOT NULL                 COMMENT '显示顺序',
    data_scope          CHAR(1)      DEFAULT '1'              COMMENT '数据范围(1全部 2自定义 3本部门 4本部门及以下 5仅本人)',
    menu_check_strictly TINYINT(1)   DEFAULT 1                COMMENT '菜单树选择项是否关联显示',
    dept_check_strictly TINYINT(1)   DEFAULT 1                COMMENT '部门树选择项是否关联显示',
    status              CHAR(1)      DEFAULT '0'              COMMENT '状态(0正常 1停用)',
    del_flag            CHAR(1)      DEFAULT '0'              COMMENT '删除标志(0存在 2删除)',
    create_by           VARCHAR(64)  DEFAULT ''               COMMENT '创建者',
    create_time         DATETIME                              COMMENT '创建时间',
    update_by           VARCHAR(64)  DEFAULT ''               COMMENT '更新者',
    update_time         DATETIME                              COMMENT '更新时间',
    remark              VARCHAR(500) DEFAULT NULL             COMMENT '备注',
    PRIMARY KEY (role_id),
    UNIQUE KEY uk_role_name (role_name)
) ENGINE=InnoDB AUTO_INCREMENT=2 DEFAULT CHARSET=utf8mb4 COMMENT='角色表';

-- ----------------------------
-- 3. 菜单表
-- ----------------------------
DROP TABLE IF EXISTS sys_menu;
CREATE TABLE sys_menu (
    menu_id     BIGINT       NOT NULL AUTO_INCREMENT  COMMENT '菜单ID',
    parent_id   BIGINT       DEFAULT 0                COMMENT '父菜单ID',
    menu_name   VARCHAR(50)  NOT NULL                 COMMENT '菜单名称',
    order_num   INT          DEFAULT 0                COMMENT '显示顺序',
    path        VARCHAR(200) DEFAULT ''               COMMENT '路由地址',
    component   VARCHAR(255) DEFAULT NULL             COMMENT '组件路径',
    query       VARCHAR(255) DEFAULT NULL             COMMENT '路由参数',
    route_name  VARCHAR(50)  DEFAULT ''               COMMENT '路由名称',
    is_frame    CHAR(1)      DEFAULT 1                COMMENT '是否为外链(0是 1否)',
    is_cache    CHAR(1)      DEFAULT 0                COMMENT '是否缓存(0缓存 1不缓存)',
    menu_type   CHAR(1)      DEFAULT ''               COMMENT '菜单类型(M目录 C菜单 F按钮)',
    visible     CHAR(1)      DEFAULT 0                COMMENT '显示状态(0显示 1隐藏)',
    status      CHAR(1)      DEFAULT 0                COMMENT '菜单状态(0正常 1停用)',
    perms       VARCHAR(100) DEFAULT NULL             COMMENT '权限标识',
    icon        VARCHAR(100) DEFAULT '#'               COMMENT '菜单图标',
    create_by   VARCHAR(64)  DEFAULT ''               COMMENT '创建者',
    create_time DATETIME                              COMMENT '创建时间',
    update_by   VARCHAR(64)  DEFAULT ''               COMMENT '更新者',
    update_time DATETIME                              COMMENT '更新时间',
    remark      VARCHAR(500) DEFAULT ''               COMMENT '备注',
    PRIMARY KEY (menu_id)
) ENGINE=InnoDB AUTO_INCREMENT=2 DEFAULT CHARSET=utf8mb4 COMMENT='菜单表';

-- ----------------------------
-- 4. 用户角色关联表
-- ----------------------------
DROP TABLE IF EXISTS sys_user_role;
CREATE TABLE sys_user_role (
    user_id BIGINT NOT NULL COMMENT '用户ID',
    role_id BIGINT NOT NULL COMMENT '角色ID',
    PRIMARY KEY (user_id, role_id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='用户角色关联表';

-- ----------------------------
-- 5. 角色菜单关联表
-- ----------------------------
DROP TABLE IF EXISTS sys_role_menu;
CREATE TABLE sys_role_menu (
    role_id BIGINT NOT NULL COMMENT '角色ID',
    menu_id BIGINT NOT NULL COMMENT '菜单ID',
    PRIMARY KEY (role_id, menu_id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='角色菜单关联表';

-- ----------------------------
-- 初始化数据
-- ----------------------------

-- 超级管理员用户 (密码: admin123, BCrypt加密)
INSERT INTO sys_user(user_id, dept_id, user_name, nick_name, email, phonenumber, sex, password, status, del_flag, create_by, create_time, remark)
VALUES (1, 100, 'admin', '超级管理员', 'admin@example.com', '15888888888', '0', '$2a$10$7JB720yubVSZvUI0rEqK/.VqGOZTH.ulu33dHOiBE8ByOhJIrdAu2', '0', '0', 'admin', sysdate(), '管理员');

-- 超级管理员角色
INSERT INTO sys_role(role_id, role_name, role_key, role_sort, status, del_flag, create_by, create_time, remark)
VALUES (1, '超级管理员', 'admin', 1, '0', '0', 'admin', sysdate(), '超级管理员角色');

-- 普通角色
INSERT INTO sys_role(role_id, role_name, role_key, role_sort, status, del_flag, create_by, create_time, remark)
VALUES (2, '普通角色', 'common', 2, '0', '0', 'admin', sysdate(), '普通角色');

-- 用户角色关联
INSERT INTO sys_user_role(user_id, role_id) VALUES (1, 1);

-- 菜单数据
INSERT INTO sys_menu(menu_id, parent_id, menu_name, order_num, path, component, menu_type, visible, status, perms, icon, create_by, create_time) VALUES
(1, 0, '系统管理', 1, 'system', NULL, 'M', '0', '0', '', 'system', 'admin', sysdate()),
(100, 1, '用户管理', 1, 'user', 'system/user/index', 'C', '0', '0', 'system:user:list', 'user', 'admin', sysdate()),
(101, 1, '角色管理', 2, 'role', 'system/role/index', 'C', '0', '0', 'system:role:list', 'peoples', 'admin', sysdate()),
(102, 1, '菜单管理', 3, 'menu', 'system/menu/index', 'C', '0', '0', 'system:menu:list', 'tree-table', 'admin', sysdate()),
(1000, 100, '用户查询', 1, '', '', 'F', '0', '0', 'system:user:query', '#', 'admin', sysdate()),
(1001, 100, '用户新增', 2, '', '', 'F', '0', '0', 'system:user:add', '#', 'admin', sysdate()),
(1002, 100, '用户修改', 3, '', '', 'F', '0', '0', 'system:user:edit', '#', 'admin', sysdate()),
(1003, 100, '用户删除', 4, '', '', 'F', '0', '0', 'system:user:remove', '#', 'admin', sysdate()),
(1004, 100, '重置密码', 5, '', '', 'F', '0', '0', 'system:user:resetPwd', '#', 'admin', sysdate()),
(1010, 101, '角色查询', 1, '', '', 'F', '0', '0', 'system:role:query', '#', 'admin', sysdate()),
(1011, 101, '角色新增', 2, '', '', 'F', '0', '0', 'system:role:add', '#', 'admin', sysdate()),
(1012, 101, '角色修改', 3, '', '', 'F', '0', '0', 'system:role:edit', '#', 'admin', sysdate()),
(1013, 101, '角色删除', 4, '', '', 'F', '0', '0', 'system:role:remove', '#', 'admin', sysdate()),
(1020, 102, '菜单查询', 1, '', '', 'F', '0', '0', 'system:menu:query', '#', 'admin', sysdate()),
(1021, 102, '菜单新增', 2, '', '', 'F', '0', '0', 'system:menu:add', '#', 'admin', sysdate()),
(1022, 102, '菜单修改', 3, '', '', 'F', '0', '0', 'system:menu:edit', '#', 'admin', sysdate()),
(1023, 102, '菜单删除', 4, '', '', 'F', '0', '0', 'system:menu:remove', '#', 'admin', sysdate());

-- 角色菜单关联（超级管理员拥有所有菜单）
INSERT INTO sys_role_menu(role_id, menu_id) VALUES
(1, 1), (1, 100), (1, 101), (1, 102),
(1, 1000), (1, 1001), (1, 1002), (1, 1003), (1, 1004),
(1, 1010), (1, 1011), (1, 1012), (1, 1013),
(1, 1020), (1, 1021), (1, 1022), (1, 1023);
