package com.pg.transaction_service.dto;

import java.math.BigDecimal;

import com.pg.transaction_service.enums.Currency;
import com.pg.transaction_service.enums.PaymentMethod;

import jakarta.persistence.Column;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

public class TransactionRequestDTO {

	@NotNull
	@Positive
	private Long merchantId;

	@NotNull
	@Positive
	private BigDecimal amount;

	@NotNull
	private Currency currency;

	@NotNull
	private PaymentMethod paymentMethod;

	public Long getMerchantId() {
		return merchantId;
	}

	public void setMerchantId(Long merchantId) {
		this.merchantId = merchantId;
	}

	public BigDecimal getAmount() {
		return amount;
	}

	public void setAmount(BigDecimal amount) {
		this.amount = amount;
	}

	public Currency getCurrency() {
		return currency;
	}

	public void setCurrency(Currency currency) {
		this.currency = currency;
	}

	public PaymentMethod getPaymentMethod() {
		return paymentMethod;
	}

	public void setPaymentMethod(PaymentMethod paymentMethod) {
		this.paymentMethod = paymentMethod;
	}



}
