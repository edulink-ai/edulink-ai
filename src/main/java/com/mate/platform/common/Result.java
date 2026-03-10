package com.mate.platform.common;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * 全局统一 API 响应格式
 */
@Data
@Schema(description = "统一响应返回对象")
public class Result<T> {

    @Schema(description = "状态码 (200表示成功)", example = "200")
    private Integer code;

    @Schema(description = "提示信息", example = "操作成功")
    private String message;

    @Schema(description = "返回的具体数据")
    private T data;

    // 成功时的静态方法
    public static <T> Result<T> success(T data) {
        Result<T> result = new Result<>();
        result.setCode(200);
        result.setMessage("操作成功");
        result.setData(data);
        return result;
    }

    public static <T> Result<T> success() {
        return success(null);
    }

    // 失败时的静态方法
    public static <T> Result<T> error(String message) {
        Result<T> result = new Result<>();
        result.setCode(500); // 500 代表业务异常
        result.setMessage(message);
        return result;
    }
}