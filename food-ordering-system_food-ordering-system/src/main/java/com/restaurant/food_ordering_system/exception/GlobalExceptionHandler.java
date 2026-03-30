// exception/GlobalExceptionHandler.java
package com.restaurant.food_ordering_system.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.context.request.WebRequest;
import java.time.LocalDateTime;
import java.util.LinkedHashMap;
import java.util.Map;

@RestControllerAdvice
public class GlobalExceptionHandler {

 
    private Map<String, Object> buildErrorBody(String message,
                                                HttpStatus status,
                                                WebRequest request) {
        Map<String, Object> body = new LinkedHashMap<>();
        body.put("timestamp", LocalDateTime.now().toString());
        body.put("status", status.value());
        body.put("error", status.getReasonPhrase());
        body.put("message", message);
        body.put("path", request.getDescription(false).replace("uri=", ""));
        return body;
    }

    // Handles: MenuItem/User/Order not found → 404
    @ExceptionHandler(ResourceNotFoundException.class)
    public ResponseEntity<Map<String, Object>> handleResourceNotFound(
            ResourceNotFoundException ex, WebRequest request) {

        return new ResponseEntity<>(
            buildErrorBody(ex.getMessage(), HttpStatus.NOT_FOUND, request),
            HttpStatus.NOT_FOUND
        );
    }

    // Handles: Invalid order status transition → 400
    @ExceptionHandler(InvalidOrderStatusException.class)
    public ResponseEntity<Map<String, Object>> handleInvalidOrderStatus(
            InvalidOrderStatusException ex, WebRequest request) {

        return new ResponseEntity<>(
            buildErrorBody(ex.getMessage(), HttpStatus.BAD_REQUEST, request),
            HttpStatus.BAD_REQUEST
        );
    }

    // Handles: Empty cart, duplicate email,
    //            missing delivery address → 400
    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<Map<String, Object>> handleIllegalArgument(
            IllegalArgumentException ex, WebRequest request) {

        return new ResponseEntity<>(
            buildErrorBody(ex.getMessage(), HttpStatus.BAD_REQUEST, request),
            HttpStatus.BAD_REQUEST
        );
    }

    // Handles: Invalid status transition from Order.advanceStatus() → 400
    @ExceptionHandler(IllegalStateException.class)
    public ResponseEntity<Map<String, Object>> handleIllegalState(
            IllegalStateException ex, WebRequest request) {

        return new ResponseEntity<>(
            buildErrorBody(ex.getMessage(), HttpStatus.BAD_REQUEST, request),
            HttpStatus.BAD_REQUEST
        );
    }

    // Catch-all — any unhandled exception → 500
    @ExceptionHandler(Exception.class)
    public ResponseEntity<Map<String, Object>> handleGlobalException(
            Exception ex, WebRequest request) {

        return new ResponseEntity<>(
            buildErrorBody("An unexpected error occurred: " + ex.getMessage(),
                          HttpStatus.INTERNAL_SERVER_ERROR, request),
            HttpStatus.INTERNAL_SERVER_ERROR
        );
    }
}