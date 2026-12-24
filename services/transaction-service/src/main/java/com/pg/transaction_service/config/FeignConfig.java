package com.pg.transaction_service.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;

import feign.RequestInterceptor;
import jakarta.servlet.http.HttpServletRequest;

@Configuration
public class FeignConfig {

	@Bean
	public RequestInterceptor forwardJwtToken() {

		return requestTemplate -> {
			ServletRequestAttributes attributes = (ServletRequestAttributes) RequestContextHolder.getRequestAttributes();
	        System.out.println("Feign Interceptor Executed");

			if (attributes != null) {

                HttpServletRequest request = attributes.getRequest();

                String authorizationHeader =
                        request.getHeader("Authorization");

                System.out.println("Authorization Header Present: "  + (authorizationHeader != null));



                if (authorizationHeader != null) {
                    requestTemplate.header("Authorization", authorizationHeader);
                }
            }else {
                System.out.println("Request Attributes are NULL");
            }
        };
    }
}