package com.ra.model.dto.response;

import lombok.*;
import org.springframework.http.HttpStatusCode;

import java.time.LocalDateTime;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Builder
public class ApiResponse <T> {
    private int httpCode;
    private boolean  success;
    private String message;
    private T data;
    private Object errors;
    private String timestamp;

    public static <T> ApiResponse<T> success(T data,String message,int httpCode) {
        return ApiResponse.<T>builder()
                .httpCode(httpCode)
                .success(true)
                .message(message)
                .data(data)
                .timestamp(LocalDateTime.now().toString())
                .build();
    }
    public static <T> ApiResponse<T> error(String error, String message, int httpCode) {
        return ApiResponse.<T>builder()
                .httpCode(httpCode)
                .success(false)
                .message(message)
                .data(null)
                .errors(error)
                .timestamp(LocalDateTime.now().toString())
                .build();
    }
}
