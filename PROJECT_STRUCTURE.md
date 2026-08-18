# 项目结构文档说明

## 一、项目概述

本项目是一个基于 **Spring Boot** 的通用项目脚手架，参考若依框架设计，采用前后端分离架构。内置用户管理、角色权限管理、菜单管理三大核心模块，集成 JWT 认证、Redis 缓存、MyBatis 持久层，开箱即用。

### 技术栈

| 分类       | 技术                          | 版本     |
| ---------- | ----------------------------- | -------- |
| 核心框架   | Spring Boot                   | 2.7.18   |
| 安全框架   | Spring Security               | 2.7.18   |
| 持久层     | MyBatis Spring Boot Starter   | 2.3.2    |
| 分页插件   | PageHelper                    | 1.4.7    |
| 数据库     | MySQL                         | 8.x      |
| 缓存       | Redis (Spring Data Redis)     | -        |
| 认证       | JWT (jjwt)                    | 0.11.5   |
| 工具库     | Hutool                        | 5.8.25   |
| JSON       | Fastjson2                     | 2.0.43   |
| 简化代码   | Lombok                        | -        |

---

## 二、目录结构总览

```
my_project_crud/
├── pom.xml                                  # Maven 依赖及构建配置
├── .gitignore                               # Git 忽略文件
├── README.md                                # 项目说明
├── sql/
│   └── init.sql                             # 数据库初始化脚本（建表+初始数据）
└── src/main/
    ├── java/com/example/scaffold/
    │   ├── ScaffoldApplication.java         # 项目启动入口
    │   ├── config/                         # ── 配置层
    │   │   ├── RedisConfig.java             #     Redis 序列化配置
    │   │   ├── MyBatisConfig.java           #     MyBatis + PageHelper 配置
    │   │   ├── CorsConfig.java              #     跨域配置
    │   │   └── SecurityConfig.java          #     Spring Security 配置
    │   ├── security/                        # ── 安全认证层
    │   │   ├── LoginUser.java              #     登录用户身份（实现 UserDetails）
    │   │   ├── JwtTokenProvider.java        #     JWT Token 生成/校验工具
    │   │   └── JwtAuthenticationFilter.java #     JWT 认证过滤器
    │   ├── framework/                       # ── 框架扩展层
    │   │   └── PermissionService.java       #     权限校验工具（SpEL: @ss.hasPermi）
    │   ├── common/                          # ── 公共模块
    │   │   ├── api/                         #     统一返回结构
    │   │   │   ├── R.java                   #         统一返回结果泛型封装
    │   │   │   ├── AjaxResult.java          #         HashMap 风格返回结构
    │   │   │   └── PageResult.java          #         分页返回结果封装
    │   │   ├── base/
    │   │   │   └── BaseEntity.java          #         实体基类（创建/更新审计字段）
    │   │   ├── constant/
    │   │   │   ├── Constants.java            #         系统通用常量
    │   │   │   └── UserConstants.java       #         用户相关常量
    │   │   ├── enums/
    │   │   │   └── BizCode.java             #         业务状态码枚举
    │   │   └── exception/
    │   │       ├── BizException.java        #         自定义业务异常
    │   │       └── GlobalExceptionHandler.java #     全局异常处理器
    │   └── system/                          # ── 业务模块
    │       ├── domain/                      #     实体/DTO
    │       │   ├── SysUser.java             #         用户实体
    │       │   ├── SysRole.java             #         角色实体
    │       │   ├── SysMenu.java             #         菜单实体
    │       │   ├── LoginBody.java          #         登录请求体
    │       │   ├── RouterVo.java            #         前端路由 VO
    │       │   └── MetaVo.java              #         路由 Meta 信息 VO
    │       ├── mapper/                      #     MyBatis Mapper 接口
    │       │   ├── SysUserMapper.java
    │       │   ├── SysRoleMapper.java
    │       │   ├── SysMenuMapper.java
    │       │   ├── SysUserRoleMapper.java   #         用户-角色关联
    │       │   └── SysRoleMenuMapper.java   #         角色-菜单关联
    │       ├── service/                     #     Service 接口及实现
    │       │   ├── ISysUserService.java
    │       │   ├── ISysRoleService.java
    │       │   ├── ISysMenuService.java
    │       │   ├── UserDetailsServiceImpl.java #    Security 用户加载实现
    │       │   └── impl/
    │       │       ├── SysUserServiceImpl.java
    │       │       ├── SysRoleServiceImpl.java
    │       │       └── SysMenuServiceImpl.java
    │       └── controller/                 #     REST API 控制器
    │           ├── AuthController.java       #         认证（登录/注册/登出）
    │           ├── SysUserController.java    #         用户管理
    │           ├── SysRoleController.java    #         角色管理
    │           └── SysMenuController.java    #         菜单管理
    └── resources/
        ├── application.yml                  #   应用配置
        └── mapper/system/                   #   MyBatis XML 映射文件
            ├── SysUserMapper.xml
            ├── SysRoleMapper.xml
            ├── SysMenuMapper.xml
            ├── SysUserRoleMapper.xml
            └── SysRoleMenuMapper.xml
```

---

## 三、分层架构说明

项目采用经典的 **Controller → Service → Mapper** 三层架构，各层职责清晰分离。

### 3.1 表现层（Controller）

负责接收 HTTP 请求、参数校验、调用 Service、返回统一结果。

| 控制器              | 路径前缀        | 功能说明                                |
| ------------------- | --------------- | --------------------------------------- |
| `AuthController`    | `/auth`         | 登录、注册、登出                        |
| `SysUserController` | `/system/user`  | 用户 CRUD、分页查询、重置密码、状态切换 |
| `SysRoleController` | `/system/role`  | 角色 CRUD、分页查询、分配菜单、状态切换 |
| `SysMenuController` | `/system/menu`  | 菜单 CRUD、树形列表、前端动态路由构建  |

### 3.2 业务层（Service）

封装核心业务逻辑，接口与实现分离。

| Service                  | 核心职责                                                  |
| ------------------------ | --------------------------------------------------------- |
| `ISysUserService`        | 用户增删改查、校验用户名唯一、重置密码、修改状态、注册    |
| `ISysRoleService`        | 角色增删改查、校验名称/权限标识唯一、分配菜单、查询用户角色 |
| `ISysMenuService`        | 菜单增删改查、构建菜单树、查询用户权限标识、构建前端路由  |
| `UserDetailsServiceImpl` | 从数据库加载用户信息及权限，供 Spring Security 认证使用    |

### 3.3 持久层（Mapper）

通过 MyBatis 注解 + XML 方式实现数据访问。

| Mapper              | 对应表          | 说明                   |
| ------------------- | --------------- | ---------------------- |
| `SysUserMapper`     | `sys_user`      | 用户表 CRUD            |
| `SysRoleMapper`     | `sys_role`      | 角色表 CRUD            |
| `SysMenuMapper`     | `sys_menu`      | 菜单表 CRUD + 权限查询 |
| `SysUserRoleMapper` | `sys_user_role` | 用户-角色关联表        |
| `SysRoleMenuMapper` | `sys_role_menu` | 角色-菜单关联表        |

---

## 四、核心模块详解

### 4.1 安全认证模块

```
请求 → JwtAuthenticationFilter → SecurityContext → Controller
         ↓                                        ↑
    JwtTokenProvider（生成/校验Token）    UserDetailsServiceImpl（加载用户权限）
```

**认证流程：**

1. 客户端调用 `POST /auth/login`，提交用户名密码
2. `AuthenticationManager` 验证凭证，成功后由 `JwtTokenProvider` 生成 JWT Token
3. 客户端后续请求携带 `Authorization: Bearer <token>` 头
4. `JwtAuthenticationFilter` 拦截请求，校验 Token 并设置 `SecurityContext`
5. Controller 通过 `@PreAuthorize("@ss.hasPermi('xxx')")` 进行权限校验

**关键类说明：**

| 类名                    | 说明                                                   |
| ----------------------- | ------------------------------------------------------ |
| `SecurityConfig`        | Security 主配置，定义白名单路径、异常处理、无状态会话  |
| `JwtTokenProvider`      | JWT 生成、解析、校验                                   |
| `JwtAuthenticationFilter` | 每次请求拦截，解析 Token 并注入认证信息               |
| `LoginUser`             | 实现 `UserDetails`，封装用户信息与权限集合             |
| `PermissionService`     | SpEL 权限校验 Bean，方法级权限控制 `@ss.hasPermi()`   |

### 4.2 统一返回与异常处理

**统一返回结构 `R<T>`：**

```json
{
  "code": 200,
  "msg": "操作成功",
  "data": {}
}
```

**分页返回结构 `PageResult<T>`：**

```json
{
  "total": 100,
  "rows": []
}
```

**异常处理：**

`GlobalExceptionHandler` 通过 `@RestControllerAdvice` 统一捕获异常并转换为 `R` 返回：

| 异常类型                          | 返回码   | 说明           |
| --------------------------------- | -------- | -------------- |
| `BizException`                    | 自定义   | 业务异常       |
| `AccessDeniedException`           | 403      | 无权限         |
| `AuthenticationException`         | 401      | 认证失败       |
| `MethodArgumentNotValidException` | 400      | 参数校验失败   |
| `Exception`                       | 500      | 其他未捕获异常 |

### 4.3 用户管理模块

**数据库表：** `sys_user`

**API 接口：**

| 方法   | 路径                        | 权限标识              | 说明         |
| ------ | --------------------------- | --------------------- | ------------ |
| GET    | `/system/user/list`         | `system:user:list`    | 分页查询用户 |
| GET    | `/system/user/{userId}`     | `system:user:query`   | 获取用户详情 |
| POST   | `/system/user`              | `system:user:add`     | 新增用户     |
| PUT    | `/system/user`              | `system:user:edit`    | 修改用户     |
| DELETE | `/system/user/{userId}`     | `system:user:remove`  | 删除用户     |
| PUT    | `/system/user/resetPwd`     | `system:user:resetPwd`| 重置密码     |
| PUT    | `/system/user/changeStatus` | `system:user:edit`    | 修改状态     |

### 4.4 角色权限管理模块

**数据库表：** `sys_role`、`sys_user_role`、`sys_role_menu`

**API 接口：**

| 方法   | 路径                         | 权限标识             | 说明           |
| ------ | ---------------------------- | -------------------- | -------------- |
| GET    | `/system/role/list`          | `system:role:list`   | 分页查询角色   |
| GET    | `/system/role/{roleId}`      | `system:role:query`  | 获取角色详情   |
| POST   | `/system/role`               | `system:role:add`    | 新增角色       |
| PUT    | `/system/role`               | `system:role:edit`   | 修改角色       |
| DELETE | `/system/role/{roleId}`      | `system:role:remove`  | 删除角色       |
| PUT    | `/system/role/changeStatus`  | `system:role:edit`   | 修改角色状态   |
| PUT    | `/system/role/assignMenus`   | `system:role:edit`   | 分配角色菜单   |
| GET    | `/system/role/user/{userId}` | `system:role:query`  | 查询用户角色   |

### 4.5 菜单管理模块

**数据库表：** `sys_menu`

**API 接口：**

| 方法   | 路径                   | 权限标识            | 说明               |
| ------ | ---------------------- | ------------------- | ------------------ |
| GET    | `/system/menu/list`    | `system:menu:list`  | 菜单列表（非分页） |
| GET    | `/system/menu/{menuId}`| `system:menu:query` | 获取菜单详情       |
| GET    | `/system/menu/getRouters` | 无（已认证即可） | 获取前端动态路由   |
| POST   | `/system/menu`         | `system:menu:add`   | 新增菜单           |
| PUT    | `/system/menu`         | `system:menu:edit`  | 修改菜单           |
| DELETE | `/system/menu/{menuId}`| `system:menu:remove`| 删除菜单           |

**菜单类型说明：**

| 类型 | 标识 | 说明                           |
| ---- | ---- | ------------------------------ |
| 目录 | `M`  | 一级菜单分组，不含具体页面     |
| 菜单 | `C`  | 具体页面菜单，对应前端组件     |
| 按钮 | `F`  | 页面内操作按钮，仅用于权限控制 |

---

## 五、数据库设计

### 5.1 ER 关系

```
sys_user  ──┐
            │ 1:N
            ↓
       sys_user_role  N:1 ──→  sys_role  ──┐
                                            │ 1:N
                                            ↓
                                      sys_role_menu  N:1 ──→  sys_menu
```

### 5.2 表结构概览

| 表名            | 说明             | 关键字段                                   |
| --------------- | ---------------- | ------------------------------------------ |
| `sys_user`      | 用户表           | user_id(PK), user_name(UK), password, status |
| `sys_role`      | 角色表           | role_id(PK), role_name(UK), role_key        |
| `sys_menu`      | 菜单表           | menu_id(PK), parent_id, menu_type, perms     |
| `sys_user_role` | 用户-角色关联表  | user_id, role_id (联合主键)                  |
| `sys_role_menu` | 角色-菜单关联表  | role_id, menu_id (联合主键)                  |

---

## 六、配置说明

### 6.1 application.yml 关键配置

| 配置项                  | 说明                         | 默认值                  |
| ----------------------- | ---------------------------- | ----------------------- |
| `server.port`           | 服务端口                     | `8080`                  |
| `spring.datasource.*`   | MySQL 数据源连接             | localhost:3306/scaffold |
| `spring.redis.*`       | Redis 连接配置               | localhost:6379         |
| `mybatis.mapper-locations` | Mapper XML 扫描路径       | `classpath*:mapper/**/*.xml` |
| `jwt.secret`            | JWT 签名密钥                 | -                       |
| `jwt.expiration`        | JWT 有效期（毫秒）           | `86400000`（24小时）    |

### 6.2 默认账号

| 用户名 | 密码       | 角色         |
| ------ | ---------- | ------------ |
| admin  | admin123   | 超级管理员   |

---

## 七、Git 提交记录

| 序号 | 提交说明                                                         |
| ---- | ---------------------------------------------------------------- |
| 1    | feat: 初始化项目骨架(pom.xml+配置文件+启动类)                     |
| 2    | feat: 搭建通用模块(统一返回R/AjaxResult/PageResult、全局异常处理、常量枚举) |
| 3    | feat: 搭建配置模块(Redis、MyBatis、Security、JWT认证、跨域)      |
| 4    | feat: 用户管理模块(domain/mapper/service/controller) + 登录认证 + 权限校验工具 |
| 5    | feat: 角色权限管理模块(domain/mapper/service/controller + 角色菜单关联 + 用户角色关联) |
| 6    | feat: 菜单管理模块(domain/mapper/service/controller + 路由构建) + 数据库初始化脚本 |
