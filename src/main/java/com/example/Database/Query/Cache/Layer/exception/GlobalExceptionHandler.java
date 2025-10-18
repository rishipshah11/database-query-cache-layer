package com.example.Database.Query.Cache.Layer.exception;

import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;

@RestControllerAdvice
public class GlobalExceptionHandler {
    @ExceptionHandler(ResourceNotFoundException.class)
    public ResponseEntity<String> handleNotFound(ResourceNotFoundException e) {
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body("❌ " + e.getMessage());
    }

    @ExceptionHandler(CacheException.class)
    public ResponseEntity<String> handleCache(CacheException e) {
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("⚠️ Cache Error: " + e.getMessage());
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<String> handleGeneral(Exception e) {
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("🚨 Unexpected Error: " + e.getMessage());
    }
}

