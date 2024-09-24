package com.sae.accounts.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import org.springframework.http.HttpStatusCode;

import java.time.LocalDateTime;

@Data @AllArgsConstructor
public class ErrorResponseDto {
    private String pathUrl;
    private HttpStatusCode statusCode;

    private String errorMessage;

    private LocalDateTime errorTime;
}
