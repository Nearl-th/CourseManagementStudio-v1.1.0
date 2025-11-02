package com.zjgsu.sjs.CourseManagementSystem.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<Response<Void>> handleIllegalArgumentException(IllegalArgumentException e) {
        return new ResponseEntity<>(
                Response.error(HttpStatus.BAD_REQUEST.value(), e.getMessage()),
                HttpStatus.BAD_REQUEST
        );
    }

    @ExceptionHandler(RuntimeException.class)
    public ResponseEntity<Response<Void>> handleRuntimeException(RuntimeException e) {
        // 检查异常消息判断是否为资源不存在
        if (e.getMessage().contains("不存在")) {
            return new ResponseEntity<>(
                    Response.error(HttpStatus.NOT_FOUND.value(), e.getMessage()),
                    HttpStatus.NOT_FOUND
            );
        }
        // 检查异常消息判断是否为冲突
        if (e.getMessage().contains("已存在") || e.getMessage().contains("已选") || e.getMessage().contains("已满")) {
            return new ResponseEntity<>(
                    Response.error(HttpStatus.CONFLICT.value(), e.getMessage()),
                    HttpStatus.CONFLICT
            );
        }
        // 其他运行时异常
        return new ResponseEntity<>(
                Response.error(HttpStatus.INTERNAL_SERVER_ERROR.value(), e.getMessage()),
                HttpStatus.INTERNAL_SERVER_ERROR
        );
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<Response<Void>> handleGenericException(Exception e) {
        return new ResponseEntity<>(
                Response.error(HttpStatus.INTERNAL_SERVER_ERROR.value(), "服务器内部错误: " + e.getMessage()),
                HttpStatus.INTERNAL_SERVER_ERROR
        );
    }
}