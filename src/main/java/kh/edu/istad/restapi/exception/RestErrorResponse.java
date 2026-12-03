package kh.edu.istad.restapi.exception;

import lombok.Builder;

import java.time.LocalDateTime;

@Builder
public record RestErrorResponse<T>(
        Integer status,
        String message,
        LocalDateTime timestamp,
        T details
) {
}
