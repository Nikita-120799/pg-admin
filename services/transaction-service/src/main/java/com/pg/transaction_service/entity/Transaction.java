package com.pg.transaction_service.entity;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import com.pg.transaction_service.enums.Currency;
import com.pg.transaction_service.enums.PaymentMethod;
import com.pg.transaction_service.enums.TransactionStatus;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.PrePersist;
import jakarta.persistence.Table;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

@Entity
@Table(name = "transactions")
@Valid
public class Transaction {


	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Id
	private Long id;

	@NotNull // application level validation
	@Positive
	@Column(nullable = false) // db level constrants
	private Long merchantId;

	@NotNull
	@Positive
	@Column(name = "amt", precision = 19, scale = 2)
	private BigDecimal amount;

	@Enumerated(EnumType.STRING)
	private Currency currency;

	@Enumerated(EnumType.STRING)
	private TransactionStatus status;

	@Enumerated(EnumType.STRING)
	private PaymentMethod paymentMethod;

	private LocalDateTime createdAt;

	@NotBlank
	@Column(name = "transaction_reference", unique = true, nullable = false)
	private String transactionReference;

	public Transaction() {
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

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

	public TransactionStatus getStatus() {
		return status;
	}

	public void setStatus(TransactionStatus status) {
		this.status = status;
	}

	public PaymentMethod getPaymentMethod() {
		return paymentMethod;
	}

	public void setPaymentMethod(PaymentMethod paymentMethod) {
		this.paymentMethod = paymentMethod;
	}

	public LocalDateTime getCreatedAt() {
		return createdAt;
	}

	/*
	 * public void setCreatedAt(LocalDateTime createdAt) { this.createdAt =
	 * createdAt; } //mannually date should not be inserted in db
	 */
	public String getTransactionReference() {
		return transactionReference;
	}

	public void setTransactionReference(String transactionReference) {
		this.transactionReference = transactionReference;
	}


	@PrePersist // @PrePersist → New record insert hone se pehle.
	public void onCreate() {
		this.createdAt = LocalDateTime.now();
	}


}
