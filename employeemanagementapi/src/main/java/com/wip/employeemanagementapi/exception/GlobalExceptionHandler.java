package com.wip.employeemanagementapi.exception;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {

	@ExceptionHandler(
			EmployeeNotFoundException.class)
	public ResponseEntity<APIResponse>
	employeeNotFound(
			EmployeeNotFoundException ex) {

		APIResponse response =
				new APIResponse(
						LocalDateTime.now(),
						404,
						ex.getMessage());

		return new ResponseEntity<>(
				response,
				HttpStatus.NOT_FOUND);
	
	}

	@ExceptionHandler(
			MethodArgumentNotValidException.class)
	public ResponseEntity<Map<String, Object>>
	argumentNotValid(
			MethodArgumentNotValidException ex) {

		Map<String, String> errors =
				new HashMap<>();

		ex.getBindingResult()
		.getFieldErrors()
		.forEach(error -> {

			errors.put(
					error.getField(),
					error.getDefaultMessage());
		});

		Map<String, Object> response =
				new HashMap<>();

		response.put(
				"timestamp",
				LocalDateTime.now());

		response.put("status", 400);

		response.put("errors", errors);

		return new ResponseEntity<>(
				response,
				HttpStatus.BAD_REQUEST);
	}

	@ExceptionHandler(Exception.class)
	public ResponseEntity<APIResponse>
	globalException(Exception ex) {

		APIResponse response =
				new APIResponse(
						LocalDateTime.now(),
						500,
						ex.getMessage());

		return new ResponseEntity<>(
				response,
				HttpStatus.INTERNAL_SERVER_ERROR);
	}
}