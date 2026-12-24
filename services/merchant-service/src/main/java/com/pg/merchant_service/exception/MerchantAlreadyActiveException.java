package com.pg.merchant_service.exception;

public class MerchantAlreadyActiveException extends RuntimeException {

	public MerchantAlreadyActiveException(String message) {
		super(message);
	}

}
