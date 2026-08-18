package com.example.scaffold.common.exception;

import com.example.scaffold.common.enums.BizCode;

/**
 * 自定义业务异常
 */
public class BizException extends RuntimeException {

    private static final long serialVersionUID = 1L;

    private final int code;

    public BizException(BizCode bizCode) {
        super(bizCode.msg());
        this.code = bizCode.code();
    }

    public BizException(BizCode bizCode, String message) {
        super(message);
        this.code = bizCode.code();
    }

    public BizException(int code, String message) {
        super(message);
        this.code = code;
    }

    public int getCode() {
        return code;
    }
}
