package com.gamehub.common;

/**
 * 通用响应结果封装类
 * 用于统一处理接口返回的数据格式
 * 
 * @param <T> 响应数据的类型
 */
public class Result<T> {
    /**
     * 响应状态码
     */
    private Integer code;
    /**
     * 响应消息
     */
    private String message;
    /**
     * 响应数据
     */
    private T data;

    /**
     * 获取响应状态码
     * 
     * @return 响应状态码
     */
    public Integer getCode() {
        return code;
    }

    /**
     * 设置响应状态码
     * 
     * @param code 响应状态码
     */
    public void setCode(Integer code) {
        this.code = code;
    }

    /**
     * 获取响应消息
     * 
     * @return 响应消息
     */
    public String getMessage() {
        return message;
    }

    /**
     * 设置响应消息
     * 
     * @param message 响应消息
     */
    public void setMessage(String message) {
        this.message = message;
    }

    /**
     * 获取响应数据
     * 
     * @return 响应数据
     */
    public T getData() {
        return data;
    }

    /**
     * 设置响应数据
     * 
     * @param data 响应数据
     */
    public void setData(T data) {
        this.data = data;
    }

    /**
     * 创建一个成功的响应结果（不带数据）
     * 
     * @param <T> 数据类型
     * @return 成功的响应结果
     */
    public static <T> Result<T> success() {
        Result<T> result = new Result<>();
        result.setCode(200);
        result.setMessage("成功");
        return result;
    }

    /**
     * 创建一个成功的响应结果（带数据）
     * 
     * @param data 响应数据
     * @param <T> 数据类型
     * @return 成功的响应结果
     */
    public static <T> Result<T> success(T data) {
        Result<T> result = new Result<>();
        result.setCode(200);
        result.setMessage("成功");
        result.setData(data);
        return result;
    }

    /**
     * 创建一个成功的响应结果（自定义消息和数据）
     * 
     * @param message 响应消息
     * @param data 响应数据
     * @param <T> 数据类型
     * @return 成功的响应结果
     */
    public static <T> Result<T> success(String message, T data) {
        Result<T> result = new Result<>();
        result.setCode(200);
        result.setMessage(message);
        result.setData(data);
        return result;
    }

    /**
     * 创建一个失败的响应结果（自定义状态码和消息）
     * 
     * @param code 响应状态码
     * @param message 响应消息
     * @param <T> 数据类型
     * @return 失败的响应结果
     */
    public static <T> Result<T> error(Integer code, String message) {
        Result<T> result = new Result<>();
        result.setCode(code);
        result.setMessage(message);
        return result;
    }

    /**
     * 创建一个失败的响应结果（默认状态码500）
     * 
     * @param message 响应消息
     * @param <T> 数据类型
     * @return 失败的响应结果
     */
    public static <T> Result<T> error(String message) {
        return error(500, message);
    }

    /**
     * 创建一个成功的响应结果（带消息，不带数据）
     * 
     * @param message 响应消息
     * @return 成功的响应结果
     */
    public static Result<Void> successWithMessage(String message) {
        Result<Void> result = new Result<>();
        result.setCode(200);
        result.setMessage(message);
        return result;
    }
}
