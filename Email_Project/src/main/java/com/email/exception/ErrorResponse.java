package com.email.exception;

import java.time.LocalDateTime;

import org.springframework.http.HttpStatus;

public class ErrorResponse {

	private String message;

	private HttpStatus httpStatus;

	private LocalDateTime time;

	public ErrorResponse() {
		super();
	}

	public ErrorResponse(String message, HttpStatus httpStatus, LocalDateTime time) {
		super();
		this.message = message;
		this.httpStatus = httpStatus;
		this.time = time;
	}

	public String getMessage() {
		return message;
	}

	public void setMessage(String message) {
		this.message = message;
	}

	public HttpStatus getHttpStatus() {
		return httpStatus;
	}

	public void setHttpStatus(HttpStatus httpStatus) {
		this.httpStatus = httpStatus;
	}

	public LocalDateTime getTime() {
		return time;
	}

	public void setTime(LocalDateTime time) {
		this.time = time;
	}

	@Override
	public String toString() {
		return "ErrorResponse [message=" + message + ", httpStatus=" + httpStatus + ", time=" + time + "]";
	}

}
