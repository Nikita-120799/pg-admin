package com.pg.merchant_service.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;

import feign.RequestInterceptor;
import feign.RequestTemplate;
import jakarta.servlet.http.HttpServletRequest;



/*### FeignConfig — JWT Token Forwarding

**Purpose:** Incoming HTTP request se JWT token read karke Feign Client ki outgoing request mein forward karna.

1. @Configuration` — Spring ko batata hai ki is class mein configuration/bean definitions hain.
2. @Bean` — Spring container mein RequestInterceptor ka bean register karta hai.
3. RequestInterceptor` — Feign ki outgoing request ko customize karta hai.
4. RequestContextHolder.getRequestAttributes()` — current request ka context deta hai.
5. ServletRequestAttributes` — Spring MVC/Servlet request context ko represent karta hai. Casting se Java ko uska specific type batate hain.
6. attributes.getRequest()` — actual incoming HTTP request deta hai.
7. request.getHeader("Authorization")` — incoming request se Authorization header read karta hai.
8. authorizationHeader != null` — check karta hai ki header available hai.
9. requestTemplate.header("Authorization", authorizationHeader)` — Feign ki outgoing request mein wahi Authorization header add karta hai.

**Overall flow:**

Postman → Merchant Service → Feign RequestInterceptor → Auth Service

**Important:** Feign automatically incoming request ka JWT token forward nahi karta. Isliye humne manually forward karne ka logic banaya.*/

@Configuration
public class FeignConfig {

	@Bean
	public RequestInterceptor forwardJwtToken() {

		return requestTemplate -> {

			ServletRequestAttributes attributes = (ServletRequestAttributes) RequestContextHolder.getRequestAttributes();

			if (attributes != null) {
				HttpServletRequest request = attributes.getRequest();
				String authorizationHeader = request.getHeader("Authorization");

				if (authorizationHeader != null) {
					requestTemplate.header("Authorization", authorizationHeader);
				}
			}
		};
	}
}
