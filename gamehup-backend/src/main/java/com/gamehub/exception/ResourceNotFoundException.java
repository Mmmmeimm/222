package com.gamehub.exception;

/**
 * 资源未找到异常类
 * 用于处理请求的资源不存在的情况
 */
public class ResourceNotFoundException extends RuntimeException {
    /**
     * 构造函数
     * 
     * @param message 异常消息
     */
    public ResourceNotFoundException(String message) {
        super(message);
    }
}
