package com.tacknine.shop.exception;
import   org.apache.coyote.BadRequestException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import jakarta.servlet.http.HttpServletRequest;

import java.time.LocalDateTime;

@RestControllerAdvice
public class GlobalExceptionHandler {

    // 🔴 NOT FOUND
    @ExceptionHandler(ResourceNotFoundException.class)
    public ResponseEntity<ErrorDetails> handleNotFound(
            ResourceNotFoundException ex,
            HttpServletRequest request) {

        ErrorDetails error = new ErrorDetails(
                LocalDateTime.now(),
                ex.getMessage(),
                request.getRequestURI()
        );

        return new ResponseEntity<>(error, HttpStatus.NOT_FOUND);
    }

    // 🟠 BAD REQUEST
    @ExceptionHandler(BadRequestException.class)
    public ResponseEntity<ErrorDetails> handleBadRequest(
            org.apache.coyote.BadRequestException ex,
            HttpServletRequest request) {

        ErrorDetails error = new ErrorDetails(
                LocalDateTime.now(),
                ex.getMessage(),
                request.getRequestURI()
        );

        return new ResponseEntity<>(error, HttpStatus.BAD_REQUEST);
    }

    // 🔵 OUT OF STOCK
    @ExceptionHandler(OutOfStockException.class)
    public ResponseEntity<ErrorDetails> handleStock(
            OutOfStockException ex,
            HttpServletRequest request) {

        ErrorDetails error = new ErrorDetails(
                LocalDateTime.now(),
                ex.getMessage(),
                request.getRequestURI()
        );

        return new ResponseEntity<>(error, HttpStatus.BAD_REQUEST);
    }

    // ⚫ GENERAL ERROR
    @ExceptionHandler(Exception.class)
    public ResponseEntity<ErrorDetails> handleAll(
            Exception ex,
            HttpServletRequest request) {

        // 🔥 IMPORTANT: show real error in logs
        ex.printStackTrace();

        ErrorDetails error = new ErrorDetails(
                LocalDateTime.now(),
                ex.getMessage(), // 👈 muhimu kuona actual error
                request.getRequestURI()
        );

        return new ResponseEntity<>(error, HttpStatus.INTERNAL_SERVER_ERROR);
    }
}