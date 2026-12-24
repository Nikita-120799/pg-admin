package com.pg.merchant_service.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

public class MerchantNotFoundException extends RuntimeException {

	public MerchantNotFoundException(String message) {
		super(message);
	}

}
