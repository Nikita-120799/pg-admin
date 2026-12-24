package com.pg.transaction_service.exception;

public class MerchantServiceTimeoutException extends RuntimeException {

	public MerchantServiceTimeoutException(String message) {
		super(message);
	}
}
