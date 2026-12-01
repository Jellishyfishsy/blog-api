package com.example.demo.dto;

import java.time.LocalDateTime;
import java.util.Map;

public record ErrorResponse(
        int status,
        String message,
        Map<String, String> errors,
        LocalDateTime timestap
    ) {
    public static ErrorResponse of(int status, String message){
        return new ErrorResponse(status, message, null, LocalDateTime.now());
    }
    
}
