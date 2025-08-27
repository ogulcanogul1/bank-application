package com.oglcn.bank.response;

public class ApiResponse<T> {
    private T data;
    private String message;
    private boolean status;

    public ApiResponse(T data, String message, boolean status) {
        this.data = data;
        this.message = message;
        this.status = status;
    }

    public ApiResponse(String message, boolean status) {
        this.message = message;
        this.status = status;
    }

    public static <T> ApiResponse<T> success(T data, String message) {
        return new ApiResponse<>(data,message, true);
    }
    public static <T> ApiResponse<T> success(String message) {
        return new ApiResponse<>(message, true);
    }
    public static <T> ApiResponse<T> error(String message) {
        return new ApiResponse<>(message, false);
    }

    public T getData() {
        return data;
    }

    public void setData(T data) {
        this.data = data;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public boolean getStatus() {
        return status;
    }

    public void setStatus(boolean status) {
        this.status = status;
    }
}
