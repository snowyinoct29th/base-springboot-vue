package com.app.common;

import lombok.Getter;

/**
 * 业务异常，抛出时会被全局异常处理器拦截并返回对应code和msg
 */
@Getter
public class BizException extends RuntimeException {

    private final int code;

    public BizException(String msg) {
        super(msg);
        this.code = 500;
    }

    public BizException(int code, String msg) {
        super(msg);
        this.code = code;
    }
}
