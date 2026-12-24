package com.pg.transaction_service.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {

	@ExceptionHandler(ResourceNotFoundException.class)
	public ResponseEntity<String> handleResourceNotFoundException(ResourceNotFoundException ex) {
		return ResponseEntity.status(HttpStatus.NOT_FOUND).body(ex.getMessage());
	}

	@ExceptionHandler(InvalidTransactionStatusException.class)
	public ResponseEntity<String> handleInvalidTransactionStatusException(InvalidTransactionStatusException ex) {
		return ResponseEntity.status(HttpStatus.CONFLICT).body(ex.getMessage());
	}

	@ExceptionHandler(MerchantNotActiveException.class)
	public ResponseEntity<String> handleMerchantNotActiveException(MerchantNotActiveException ex) {
		return ResponseEntity.status(HttpStatus.CONFLICT).body(ex.getMessage());
	}

	@ExceptionHandler(MerchantServiceUnavailableException.class)
	public ResponseEntity<String> handleMerchantServiceUnavailableException(MerchantServiceUnavailableException ex) {
		return ResponseEntity.status(HttpStatus.SERVICE_UNAVAILABLE).body(ex.getMessage());
	}

	@ExceptionHandler(MerchantServiceTimeoutException.class)
	public ResponseEntity<String> handleMerchantServiceTimeoutException(MerchantServiceTimeoutException ex) {
		return ResponseEntity.status(HttpStatus.GATEWAY_TIMEOUT).body(ex.getMessage());
	}

}
