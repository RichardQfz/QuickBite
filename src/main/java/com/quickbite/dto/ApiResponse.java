package com.quickbite.dto;

import lombok.Data;
import java.time.Instant;

/**
 * 统一 API 响应格式
 * 适用于所有接口，方便前端网页统一处理
 */
@Data
public class ApiResponse<T> {
    /**
     * 请求是否成功
     */
    private boolean success;

    /**
     * 响应数据（成功时返回，失败时为 null）
     */
    private T data;

    /**
     * 响应消息
     */
    private String message;

    /**
     * 响应时间戳
     */
    private Instant timestamp;

    /**
     * 私有构造函数
     */
    private ApiResponse() {
        this.timestamp = Instant.now();
    }

    /**
     * 成功响应（带数据和消息）
     */
    public static <T> ApiResponse<T> success(T data, String message) {
        ApiResponse<T> response = new ApiResponse<>();
        response.setSuccess(true);
        response.setData(data);
        response.setMessage(message);
        return response;
    }

    /**
     * 成功响应（带数据，默认消息）
     */
    public static <T> ApiResponse<T> success(T data) {
        return success(data, "Success");
    }

    /**
     * 失败响应
     */
    public static <T> ApiResponse<T> error(String message) {
        ApiResponse<T> response = new ApiResponse<>();
        response.setSuccess(false);
        response.setData(null);
        response.setMessage(message);
        return response;
    }
}
