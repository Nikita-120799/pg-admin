package com.pg.merchant_service.exception;

import java.util.HashMap;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import feign.FeignException;

@RestControllerAdvice
public class GlobalExceptionHandler {

	@ExceptionHandler(MerchantNotFoundException.class)
	public ResponseEntity<String> handleMerchantNotFoundException(MerchantNotFoundException ex) {
		return ResponseEntity.status(HttpStatus.NOT_FOUND).body(ex.getMessage());
	}

	@ExceptionHandler(MethodArgumentNotValidException.class)
	public ResponseEntity<Map<String, String>> handleValidationException(MethodArgumentNotValidException ex)

	{
		Map<String, String> errors = new HashMap<>();
		ex.getBindingResult().getFieldErrors()
				.forEach(error -> errors.put(error.getField(), error.getDefaultMessage()));

		return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(errors);
	}

	@ExceptionHandler(MerchantAlreadyActiveException.class)
	public ResponseEntity<String> handleMerchantAlreadyActiveException(MerchantAlreadyActiveException ex) {
		return ResponseEntity.status(HttpStatus.CONFLICT).body(ex.getMessage());
	}

	@ExceptionHandler(MerchantAlreadyExistsException.class)
	public ResponseEntity<String> handleMerchantAlreadyExistsException(MerchantAlreadyExistsException ex) {
		return ResponseEntity.status(HttpStatus.CONFLICT).body(ex.getMessage());
	}

	@ExceptionHandler(MerchantInvalidStatusException.class)
	public ResponseEntity<String> handleMerchantInvalidStatusException(MerchantInvalidStatusException ex) {
		return ResponseEntity.status(HttpStatus.CONFLICT).body(ex.getMessage());
	}

	@ExceptionHandler(InvalidPageSizeException.class)
	public ResponseEntity<String> handleInvalidPageSizeException(InvalidPageSizeException ex) {
		return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(ex.getMessage());
	}

	@ExceptionHandler(InvalidSortFieldException.class)
	public ResponseEntity<String> handleInvalidSortFieldException(InvalidSortFieldException ex) {
		return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(ex.getMessage());
	}

	@ExceptionHandler(InvalidDirectionException.class)
	public ResponseEntity<String> handleInvalidDirectionException(InvalidDirectionException ex) {
		return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(ex.getMessage());
	}

	@ExceptionHandler(FeignException.class)
	public ResponseEntity<String> handleFeignException(FeignException ex){
	return ResponseEntity.status(ex.status()).body(ex.getMessage());
	}

	}
