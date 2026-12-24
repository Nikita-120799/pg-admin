package com.pg.merchant_service.exception;

public class MerchantInvalidStatusException extends RuntimeException {

	public MerchantInvalidStatusException(String message) {
		super(message);
	}
}