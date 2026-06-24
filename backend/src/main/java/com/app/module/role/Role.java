package com.app.module.role;

import com.app.common.BaseEntity;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.util.List;

@Data
@EqualsAndHashCode(callSuper = true)
@TableName("sys_role")
public class Role extends BaseEntity {
    private String name;
    private String code;
    private String remark;
    private Integer status; // 1正常 0禁用

    @TableField(exist = false)
    private List<Long> menuIds;
}
