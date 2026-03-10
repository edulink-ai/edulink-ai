package com.mate.platform.common.exception;

import com.mate.platform.common.ResultCode;
import lombok.Getter;

/**
 * 自定义业务异常
 * 用于处理所有预期的业务逻辑错误（如：账号密码错误、用户不存在等）
 */
@Getter
public class BusinessException extends RuntimeException {

    private final Integer code;

    // 方式1：只传错误信息 (默认走 500 状态码)
    public BusinessException(String message) {
        super(message);
        this.code = ResultCode.FAILED.getCode();
    }

    // 方式2：传自定义状态码和信息
    public BusinessException(Integer code, String message) {
        super(message);
        this.code = code;
    }

    // 方式3：直接传枚举类
    public BusinessException(ResultCode resultCode) {
        super(resultCode.getMessage());
        this.code = resultCode.getCode();
    }
}