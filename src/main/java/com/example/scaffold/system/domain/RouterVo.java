package com.example.scaffold.system.domain;

import lombok.Data;

import java.io.Serializable;
import java.util.List;

/**
 * 路由配置（前端菜单树）
 */
@Data
public class RouterVo implements Serializable {

    private static final long serialVersionUID = 1L;

    /** 路由名字 */
    private String name;

    /** 路由地址 */
    private String path;

    /** 是否隐藏 true隐藏 false显示 */
    private boolean hidden;

    /** 组件路径 */
    private String component;

    /** 路由参数 */
    private String query;

    /** 路由重定向 */
    private String redirect;

    /** 路由缓存 */
    private boolean keepAlive;

    /** 是否总是显示 */
    private boolean alwaysShow;

    /** 其他参数 */
    private MetaVo meta;

    /** 子路由 */
    private List<RouterVo> children;
}
