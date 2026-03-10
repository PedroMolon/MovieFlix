package com.pedromolon.movieflix.exception;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(ResourceNotFoundException.class)
    public ResponseEntity<ErrorDetails> handleResourceNotFound(ResourceNotFoundException ex) {
        ErrorDetails error = new ErrorDetails(
                404,
                ex.getMessage(),
                System.currentTimeMillis()
        );
        return ResponseEntity.status(404).body(error);
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ErrorDetails> handleGenericError() {
        ErrorDetails error = new ErrorDetails(
                500,
                "Erro interno",
                System.currentTimeMillis()
        );
        return ResponseEntity.status(500).body(error);
    }

}
