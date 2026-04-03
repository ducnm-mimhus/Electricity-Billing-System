package com.billing.system.springtraining.exception;

import com.billing.system.springtraining.dto.response.ApiResponseDto;
import jakarta.validation.ValidationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(RuntimeException.class)
    public ResponseEntity<ApiResponseDto<Object>> handleUserNotFoundException(RuntimeException err) {
        ApiResponseDto<Object> response = new ApiResponseDto<>(
                HttpStatus.NOT_FOUND.value(),
                err.getMessage(),
                null
        );
        return new ResponseEntity<>(response, HttpStatus.NOT_FOUND);
    }

    @ExceptionHandler(ValidationException.class)
    public ResponseEntity<ApiResponseDto<Object>> handleFormatException(ValidationException err) {
        ApiResponseDto<Object> response = new ApiResponseDto<>(
                HttpStatus.UNPROCESSABLE_ENTITY.value(),
                err.getMessage(),
                null
        );
        return new ResponseEntity<>(response, HttpStatus.UNPROCESSABLE_ENTITY);
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ApiResponseDto<Object>> handleGeneralException(Exception err) {
        ApiResponseDto<Object> response = new ApiResponseDto<>(
                HttpStatus.INTERNAL_SERVER_ERROR.value(),
                "Server error: " + err.getMessage(),
                null
        );
        return new ResponseEntity<>(response, HttpStatus.INTERNAL_SERVER_ERROR);
    }
}
