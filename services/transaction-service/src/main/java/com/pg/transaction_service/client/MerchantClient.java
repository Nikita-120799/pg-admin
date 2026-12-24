package com.pg.transaction_service.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.pg.transaction_service.dto.TransactionMerchantResponseDTO;


@FeignClient("MERCHANT-SERVICE") //It means feign discovers the merchant service from eureka and send the request
public interface MerchantClient {

	@GetMapping("/api/merchants/{id}")
	public TransactionMerchantResponseDTO getMerchantById(@PathVariable("id") Long id) ;
}
