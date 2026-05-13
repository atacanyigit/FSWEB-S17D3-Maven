package com.workintech.zoo.exceptions;

import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@Slf4j
@RestControllerAdvice // ControllerAdvice yerine bunu kullanmak daha garantidir
public class ZooGlobalExceptionHandler {

    // 1. Spesifik ZooException hataları için
    @ExceptionHandler(ZooException.class)
    public ResponseEntity<ZooErrorResponse> handleException(ZooException exception) {
        ZooErrorResponse response = new ZooErrorResponse(
                exception.getMessage(),
                exception.getHttpStatus().value(),
                System.currentTimeMillis()
        );
        log.error("ZooException occurred: {}", exception.getMessage());
        return new ResponseEntity<>(response, exception.getHttpStatus());
    }

    // 2. Diğer tüm genel hatalar için (Testin beklediği BAD_REQUEST (400) dönüşü ile)
    @ExceptionHandler(Exception.class)
    public ResponseEntity<ZooErrorResponse> handleGenericException(Exception exception) {
        ZooErrorResponse errorResponse = new ZooErrorResponse(
                exception.getMessage(),
                HttpStatus.BAD_REQUEST.value(), // Test 400 beklediği için burası önemli
                System.currentTimeMillis()
        );
        log.error("Generic Exception occurred: {}", exception.getMessage());
        return new ResponseEntity<>(errorResponse, HttpStatus.BAD_REQUEST);
    }
}