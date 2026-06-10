package com.example.demo.dto.response;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ApiResponseDTO<T> {

    private int code;
    private String message;
    private T data;

    public static <T> ApiResponseDTO<T> success(int code, String message, T data) {
        return new ApiResponseDTO<>(code, message, data);
    }

    public static <T> ApiResponseDTO<T> error(int code, String message) {
        return new ApiResponseDTO<>(code, message, null);
    }

}
