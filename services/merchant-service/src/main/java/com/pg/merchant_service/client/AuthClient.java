package com.pg.merchant_service.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;

@FeignClient(name = "AUTH-SERVICE") // it tells to feign client to forward the request to auth
public interface AuthClient {

	@GetMapping("/api/auth/test")
	public String test();

}