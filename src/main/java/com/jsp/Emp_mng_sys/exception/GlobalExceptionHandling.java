package com.jsp.Emp_mng_sys.exception;

import java.util.HashMap;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandling 
{
	
	
	@ExceptionHandler(UserNotFoundException.class)
	public ResponseEntity<String> userNotFound(UserNotFoundException userNotFoundException)
	{
		return new ResponseEntity<String> (userNotFoundException.getMessage(), HttpStatus.NOT_FOUND);
	}
	
	@ExceptionHandler(InvalidOtpException.class)
	public ResponseEntity<String> invalidOtp(InvalidOtpException invalidOtpException)
	{
		return new ResponseEntity<String> (invalidOtpException.getMessage(), HttpStatus.BAD_REQUEST);
	}
	
	
	@ExceptionHandler(MethodArgumentNotValidException.class)
	public ResponseEntity<Map<String, String>> invalidData(MethodArgumentNotValidException exception)
	{
		 Map<String, String> errors = new HashMap<>();

		    for (FieldError error : exception.getBindingResult().getFieldErrors())
		    {
		        errors.put(error.getField(), error.getDefaultMessage());
		    }

		    return new ResponseEntity<>(errors, HttpStatus.BAD_REQUEST);
	}
}
