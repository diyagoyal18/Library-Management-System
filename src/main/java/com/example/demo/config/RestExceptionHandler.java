package com.example.demo.config;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class RestExceptionHandler {

    @ExceptionHandler(RuntimeException.class)
    public ResponseEntity<String> handleRuntime(RuntimeException ex) {
        var msg = ex.getMessage();
        if ("User already exists".equals(msg) || msg != null && msg.contains("Invalid")) {
            return ResponseEntity.badRequest().body(msg);
        }
        return ResponseEntity.status(500).body(msg);
    }
}
