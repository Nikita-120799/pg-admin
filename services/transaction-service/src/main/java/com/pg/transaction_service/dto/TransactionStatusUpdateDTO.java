package com.pg.transaction_service.dto;

import com.pg.transaction_service.enums.TransactionStatus;

import jakarta.validation.constraints.NotNull;

public class TransactionStatusUpdateDTO {

	@NotNull
	private TransactionStatus status;

	public TransactionStatus getStatus() {
		return status;
	}

	public void setStatus(TransactionStatus status) {
		this.status = status;
	}


}
