package com.tcs.exception;

import java.time.LocalDate;
import java.time.LocalDateTime;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;


@RestControllerAdvice
public class GlobalExceptionHandler {
	
	@ExceptionHandler (value = IdNotFoundException.class)
	public ResponseEntity<ErrorInfo> handleException(IdNotFoundException exception) {
		
		ErrorInfo errorinfo = new ErrorInfo();
		errorinfo.setErrorMessage(exception.getMessage());
		errorinfo.setHttpStatus(HttpStatus.NOT_FOUND);
		errorinfo.setLocalDateTime(LocalDateTime.now());
		
		return new ResponseEntity<ErrorInfo>(errorinfo, HttpStatus.NOT_FOUND);
	}
	
	@ExceptionHandler (value = InvalidAgeException.class)
	public String handleAgeException(InvalidAgeException exception) {
		return exception.getMessage();
	}
	

}
