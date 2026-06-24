package com.app.module.menu;

import com.app.common.BaseEntity;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.util.List;

@Data
@EqualsAndHashCode(callSuper = true)
@TableName("sys_menu")
public class Menu extends BaseEntity {
    private Long parentId;
    private String name;
    private String path;
    private String component;
    private String icon;
    private Integer sort;
    private Integer type;   // 0目录 1菜单 2按钮
    private String perm;    // 权限标识，如 user:list
    private Integer visible; // 1显示 0隐藏

    @TableField(exist = false)
    private List<Menu> children;
}
