package com.pg.auth_service.exception;

public class InvalidUserException extends RuntimeException {

	public InvalidUserException(String message) {
		super(message);
	}
}
