package com.example.todo_app.exception;

import java.time.LocalDateTime;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.context.request.WebRequest;

@ControllerAdvice // Marks this class as a global exception handler for the entire application
public class GlobalExceptionHandler {

    // Handle custom exceptions of type TodoApiException
    @ExceptionHandler(TodoApiException.class)
    public ResponseEntity<ErrorDetails> handleTodoAPIException(
            TodoApiException exception, // The thrown exception
            WebRequest webRequest) {   // Contains details about the web request where the exception occurred

        // Create an ErrorDetails object to structure the response
        ErrorDetails errorDetails = new ErrorDetails(
                LocalDateTime.now(),             // Timestamp of the error
                exception.getMessage(),          // Error message from the exception
                webRequest.getDescription(false) // Description of the request (URL/path)
        );

        // Return the error details with HTTP status 400 Bad Request
        return new ResponseEntity<>(errorDetails, HttpStatus.BAD_REQUEST);
    }

    // You can add more handlers here for other exceptions, e.g., NullPointerException, DataIntegrityViolationException, etc.
    // Example:
    // @ExceptionHandler(Exception.class)
    // public ResponseEntity<ErrorDetails> handleGlobalException(Exception exception, WebRequest webRequest) { ... }
}
