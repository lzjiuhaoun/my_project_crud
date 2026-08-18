package com.example.scaffold.system.domain;

import lombok.Data;

import java.io.Serializable;

/**
 * 路由meta信息
 */
@Data
public class MetaVo implements Serializable {

    private static final long serialVersionUID = 1L;

    /** 设置该路由在侧边栏和面包屑中展示的名字 */
    private String title;

    /** 设置该路由的图标 */
    private String icon;

    /** 设置为true则不会被缓存 */
    private boolean noCache;

    /** 内链地址 */
    private String link;

    public MetaVo() {
    }

    public MetaVo(String title, String icon, boolean noCache, String link) {
        this.title = title;
        this.icon = icon;
        this.noCache = noCache;
        this.link = link;
    }
}
