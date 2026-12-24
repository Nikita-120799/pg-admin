package com.pg.transaction_service.exception;


public class InvalidTransactionStatusException extends RuntimeException {

	public InvalidTransactionStatusException(String message) {
		super(message);
	}

}
