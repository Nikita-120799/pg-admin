package com.pg.transaction_service.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

//this merchant response call we have created because to support loose coupling because merchant service and transaction service are two different projects
public class TransactionMerchantResponseDTO {
	private Long id;
	private String name;
	private String email;
	private String status;
	private String merchantCode;

	public TransactionMerchantResponseDTO() {
		super();
	}
	public TransactionMerchantResponseDTO(Long id, String name, String email, String status,String merchantCode) {
		super();
		this.id = id;
		this.name = name;
		this.email = email;
		this.status = status;
		this.merchantCode = merchantCode;
	}
	public Long getId() {
		return id;
	}
	public void setId(Long id) {
		this.id = id;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	public String getStatus() {
		return status;
	}
	public void setStatus(String status) {
		this.status = status;
	}
	public String getMerchantCode() {
		return merchantCode;
	}
	public void setMerchantCode(String merchantCode) {
		this.merchantCode = merchantCode;
	}
}
