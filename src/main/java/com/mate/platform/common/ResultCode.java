package com.mate.platform.common;

/**
 * API 统一返回状态码字典
 */
public enum ResultCode {

    // 成功状态码
    SUCCESS(200, "操作成功"),

    // 客户端级错误
    VALIDATE_FAILED(400, "参数检验失败"),
    UNAUTHORIZED(401, "暂未登录或 Token 已经过期"),
    FORBIDDEN(403, "没有相关权限，拒绝访问"),
    NOT_FOUND(404, "请求的资源不存在"),

    // 服务端级错误
    FAILED(500, "系统内部异常，请联系管理员");

    private final Integer code;
    private final String message;

    ResultCode(Integer code, String message) {
        this.code = code;
        this.message = message;
    }

    public Integer getCode() {
        return code;
    }

    public String getMessage() {
        return message;
    }
}