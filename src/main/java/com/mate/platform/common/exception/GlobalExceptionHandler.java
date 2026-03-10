package com.mate.platform.common.exception;

import com.mate.platform.common.Result;
import com.mate.platform.common.ResultCode;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.validation.BindingResult;
import org.springframework.validation.FieldError;
import org.springframework.web.HttpRequestMethodNotSupportedException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.stream.Collectors;

/**
 * 企业级全局异常拦截器 (精细化版)
 */
@Slf4j
@RestControllerAdvice
public class GlobalExceptionHandler {

    /**
     * 1. 拦截【自定义业务异常】 (例如：账号密码错误、用户被冻结)
     */
    @ExceptionHandler(BusinessException.class)
    public Result<Void> handleBusinessException(BusinessException e) {
        log.warn("【业务逻辑异常】: {}", e.getMessage());
        return Result.error(e.getCode(), e.getMessage());
    }

    /**
     * 2. 拦截【表单参数校验异常】 (@Validated 校验失败)
     * 把 DTO 里所有的报错信息收集起来，用逗号拼好还给前端
     */
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public Result<Void> handleValidException(MethodArgumentNotValidException e) {
        BindingResult bindingResult = e.getBindingResult();
        // 使用 Java 8 Stream 优雅地拼接所有错误信息
        String errorMessage = bindingResult.getFieldErrors().stream()
                .map(FieldError::getDefaultMessage)
                .collect(Collectors.joining(", "));

        log.warn("【参数校验失败】: {}", errorMessage);
        return Result.error(ResultCode.VALIDATE_FAILED.getCode(), errorMessage);
    }

    /**
     * 3. 拦截【HTTP 请求方式错误】 (例如：应该用 POST，前端却用了 GET)
     */
    @ExceptionHandler(HttpRequestMethodNotSupportedException.class)
    public Result<Void> handleMethodNotSupportedException(HttpRequestMethodNotSupportedException e) {
        log.warn("【请求方式错误】: 接口不支持 {} 请求", e.getMethod());
        return Result.error(ResultCode.FAILED.getCode(), "请求方式错误，请检查 API 文档");
    }

    /**
     * 4. 拦截【JSON 格式解析错误】 (例如：前端传的 JSON 少了个引号或逗号)
     */
    @ExceptionHandler(HttpMessageNotReadableException.class)
    public Result<Void> handleMessageNotReadableException(HttpMessageNotReadableException e) {
        log.warn("【JSON 解析失败】: 请求体格式不正确");
        return Result.error(ResultCode.VALIDATE_FAILED.getCode(), "请求参数格式错误，请检查 JSON 结构");
    }

    /**
     * 5. 拦截【所有未知的系统异常】 (例如：空指针、数据库连不上、SQL 写错)
     */
    @ExceptionHandler(Exception.class)
    public Result<Void> handleException(Exception e) {
        log.error("【系统未知崩溃】: ", e); // 这里必须打印完整异常栈，方便我们修 Bug
        return Result.error(ResultCode.FAILED.getCode(), "服务器开小差了，系统工程师正在火速抢修中...");
    }
}