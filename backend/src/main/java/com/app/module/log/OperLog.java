package com.app.module.log;

import com.app.common.BaseEntity;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@EqualsAndHashCode(callSuper = true)
@TableName("sys_oper_log")
public class OperLog extends BaseEntity {
    private String module;
    private String action;
    private String method;
    private String params;
    private String ip;
    private Long userId;
    private String username;
    private Long costTime; // 毫秒
    private Integer status; // 1成功 0失败
    private String errorMsg;
}
