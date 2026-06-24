package com.app.common;

/**
 * 全局常量
 */
public final class Constants {

    private Constants() {}

    /** Redis中Token前缀 */
    public static final String TOKEN_PREFIX = "token:";

    /** Token有效期7天（秒） */
    public static final long TOKEN_EXPIRE_SECONDS = 7 * 24 * 3600;

    /** 默认分页大小 */
    public static final int DEFAULT_PAGE_SIZE = 20;

    /** 超级管理员角色标识 */
    public static final String ROLE_ADMIN = "admin";
}
