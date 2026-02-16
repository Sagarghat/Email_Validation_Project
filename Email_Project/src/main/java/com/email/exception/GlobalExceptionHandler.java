package com.email.exception;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {

	@ExceptionHandler(EmailException.class)
	public ResponseEntity<ErrorResponse> emailExceptionHandler(EmailException exception) {
		ErrorResponse errorResponse = new ErrorResponse(exception.getMessage(), exception.getHttpStatus(),
				LocalDateTime.now());
		return new ResponseEntity<>(errorResponse, exception.getHttpStatus());

	}

	@ExceptionHandler(ExtensionNotValidException.class)
	public ResponseEntity<ErrorResponse> extensionExceptionHandler(ExtensionNotValidException exception) {
		ErrorResponse errorResponse = new ErrorResponse(exception.getMessage(), exception.getHttpStatus(),
				LocalDateTime.now());
		return new ResponseEntity<>(errorResponse, exception.getHttpStatus());

	}

	@ExceptionHandler(MethodArgumentNotValidException.class)
	public ResponseEntity<ErrorResponse> methodArgumentNotValidExceptionHandler(MethodArgumentNotValidException ex) {

		List<String> errors = new ArrayList<>();
		ex.getBindingResult().getFieldErrors().forEach(error -> {
			String message = error.getDefaultMessage();
			errors.add(message);
		});
		ErrorResponse response;
		if (errors.size() > 1) {
			response = new ErrorResponse(errors.toString(), HttpStatus.BAD_REQUEST, LocalDateTime.now());
			return new ResponseEntity<>(response, HttpStatus.BAD_REQUEST);
		} else {
			response = new ErrorResponse(errors.get(0), HttpStatus.BAD_REQUEST, LocalDateTime.now());
			return new ResponseEntity<>(response, HttpStatus.BAD_REQUEST);
		}

	}
}
