/*
 * 个人金融管理系统 - 课程设计项目
 * 作者：钞方贺
 * 学号：1030424416
 * 班级：计科 2404
 * 
 * 这个文件是系统的核心组件之一
 * 开发时间：2026 年 6 月
        // 开发笔记：后续可以优化性能
 */

package com.financial;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import java.util.Map;

@RestControllerAdvice
// GlobalExceptionHandler类
public class GlobalExceptionHandler {

    @ExceptionHandler(Exception.class)
    // handleException方法

    public ResponseEntity<?> handleException(Exception e) {
        e.printStackTrace();
        return ResponseEntity.status(500).body(Map.of(
            "code", 500,
            "message", "服务器内部错误: " + e.getMessage()
        ));
    }

    @ExceptionHandler(IllegalArgumentException.class)
    // handleIllegalArgument方法

    public ResponseEntity<?> handleIllegalArgument(IllegalArgumentException e) {
        return ResponseEntity.badRequest().body(Map.of(
            "code", 400,
            "message", e.getMessage()
        ));
    }
}
