package com.scaler.passwordgenerator.exception;

import com.scaler.passwordgenerator.dto.PasswordResponseDto;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

@ControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<PasswordResponseDto> handleIllegalArgumentException(IllegalArgumentException ex) {
        PasswordResponseDto response = new PasswordResponseDto(
                null,
                ex.getMessage(),
                false
        );
        return new ResponseEntity<>(response, HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<PasswordResponseDto> handleGenericException(Exception ex) {
        PasswordResponseDto response = new PasswordResponseDto(
                null,
                "An error occurred while generating the password",
                false
        );
        return new ResponseEntity<>(response, HttpStatus.INTERNAL_SERVER_ERROR);
    }
}