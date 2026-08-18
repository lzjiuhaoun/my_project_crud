package com.example.scaffold.system.domain;

import com.example.scaffold.common.base.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.Size;
import java.util.List;

/**
 * 系统角色实体
 */
@Data
@EqualsAndHashCode(callSuper = true)
public class SysRole extends BaseEntity {

    private static final long serialVersionUID = 1L;

    /** 角色ID */
    private Long roleId;

    /** 角色名称 */
    @NotBlank(message = "角色名称不能为空")
    @Size(min = 2, max = 30, message = "角色名称长度必须在2到30个字符之间")
    private String roleName;

    /** 角色权限字符串 */
    @NotBlank(message = "角色权限不能为空")
    private String roleKey;

    /** 显示顺序 */
    private Integer roleSort;

    /** 数据范围（1全部 2自定义 3本部门 4本部门及以下 5仅本人） */
    private String dataScope;

    /** 菜单树选择项是否关联显示 */
    private boolean menuCheckStrictly;

    /** 部门树选择项是否关联显示 */
    private boolean deptCheckStrictly;

    /** 角色状态（0正常 1停用） */
    private String status;

    /** 删除标志（0存在 2删除） */
    private String delFlag;

    /** 备注 */
    private Boolean flag = false;

    /** 菜单ID列表（用于角色分配菜单） */
    private List<Long> menuIds;
}
