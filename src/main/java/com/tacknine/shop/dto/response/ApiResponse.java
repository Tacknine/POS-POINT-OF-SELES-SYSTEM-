package com.tacknine.shop.dto.response;

import java.time.LocalDateTime;

public class ApiResponse<T> {

    private boolean success;
    private int statusCode;
    private String message;
    private String path;
    private T data;
    private LocalDateTime timestamp;

    public ApiResponse() {
        this.timestamp = LocalDateTime.now();
    }

    public ApiResponse(boolean success,
                       int statusCode,
                       String message,
                       String path,
                       T data) {

        this.success = success;
        this.statusCode = statusCode;
        this.message = message;
        this.path = path;
        this.data = data;
        this.timestamp = LocalDateTime.now();
    }

    // getters & setters

    public boolean isSuccess() {
        return success;
    }

    public void setSuccess(boolean success) {
        this.success = success;
    }

    public int getStatusCode() {
        return statusCode;
    }

    public void setStatusCode(int statusCode) {
        this.statusCode = statusCode;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public String getPath() {
        return path;
    }

    public void setPath(String path) {
        this.path = path;
    }

    public T getData() {
        return data;
    }

    public void setData(T data) {
        this.data = data;
    }

    public LocalDateTime getTimestamp() {
        return timestamp;
    }

    public void setTimestamp(LocalDateTime timestamp) {
        this.timestamp = timestamp;
    }
}