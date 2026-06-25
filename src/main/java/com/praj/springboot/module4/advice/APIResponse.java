package com.praj.springboot.module4.advice;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class APIResponse<T> {

//    @JsonFormat(pattern = "hh:mm:ss dd-MM-yyyy")
    private LocalDateTime timeStamp;
    private T data;
    private APIError error;

    public APIResponse(T data) {
        this();
        this.data = data;
    }

    public APIResponse(APIError error) {
        this();
        this.error = error;
    }

    public APIResponse() {
        this.timeStamp = LocalDateTime.now();
    }
}
