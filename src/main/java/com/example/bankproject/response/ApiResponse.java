package com.example.bankproject.response;

import java.time.LocalDateTime;

public class ApiResponse <T>{
    private int status;
    private String message;
    private T data;
    private LocalDateTime timestamp=LocalDateTime.now();

    public ApiResponse(int status,String message,T data) {
        this.status = status;
        this.message = message;
        this.data = data;
        this.timestamp = timestamp;
    }


    public int getStatus() {
        return status;
    }

    public void setStatus(int status) {
        this.status = status;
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

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }
}
