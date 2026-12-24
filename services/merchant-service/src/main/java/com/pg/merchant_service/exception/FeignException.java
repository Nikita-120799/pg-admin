package com.pg.merchant_service.exception;

public class FeignException extends RuntimeException {

	public FeignException(String message) {
		super(message);
	}

}
