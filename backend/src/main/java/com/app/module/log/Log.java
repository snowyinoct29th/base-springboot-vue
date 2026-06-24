package com.app.module.log;

import java.lang.annotation.*;

/**
 * 操作日志注解 — 标记在Controller方法上，AOP自动记录
 */
@Target(ElementType.METHOD)
@Retention(RetentionPolicy.RUNTIME)
@Documented
public @interface Log {
    String module() default "";
    String action() default "";
}
