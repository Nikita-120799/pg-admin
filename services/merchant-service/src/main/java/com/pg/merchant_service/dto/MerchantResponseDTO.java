package com.pg.merchant_service.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;


public class MerchantResponseDTO {
	private Long id;
	private String name;
	private String email;
	private String status;
	private String merchantCode;

	public MerchantResponseDTO() {
		super();
	}
	public MerchantResponseDTO(Long id, String name, String email, String status,String merchantCode) {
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
