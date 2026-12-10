package com.example.approvalflow.exception;
import java.time.Instant;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import com.example.approvalflow.common.ApiErrorResponse;

import jakarta.servlet.http.HttpServletRequest;
@RestControllerAdvice
public class GlobalExceptionHandler {
    @ExceptionHandler(ResourceNotFoundException.class)
    ResponseEntity<ApiErrorResponse> notFound(
        ResourceNotFoundException ex, HttpServletRequest request) {
            var body = new ApiErrorResponse(false, ex.getMessage(), 404,
            request.getRequestURI(), Instant.now(), Map.of());
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(body);
}

}