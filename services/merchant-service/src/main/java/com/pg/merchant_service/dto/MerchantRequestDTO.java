package com.pg.merchant_service.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

public class MerchantRequestDTO {

	@NotBlank(message = "Merchant name should not be blank")
	private String name;

	@NotBlank(message = "Merchant email is required")
	@Email(message = "Invalid email format")
	private String email;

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




}
