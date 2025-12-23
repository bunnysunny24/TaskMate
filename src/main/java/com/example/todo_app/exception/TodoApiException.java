package com.example.todo_app.exception;

import org.springframework.http.HttpStatus;

public class TodoApiException extends RuntimeException {

    private final HttpStatus status;
    private final String message;

    public TodoApiException(HttpStatus status, String message) {
        super(message);
        this.status = status;
        this.message = message;
    }

	public HttpStatus getStatus() {
		return status;
	}

	public String getMessage() {
		return message;
	}
}
