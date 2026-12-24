package com.pg.merchant_service.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

import com.pg.merchant_service.filter.JwtAuthenticationFilter;

@Configuration
public class SecurityConfig {

	private final JwtAuthenticationFilter jwtAuthenticationFilter;

	public SecurityConfig(JwtAuthenticationFilter jwtAuthenticationFilter) {
		this.jwtAuthenticationFilter = jwtAuthenticationFilter;
	}

	/*	@Bean
	public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception{
		http.csrf(csrf -> csrf.disable())
		.sessionManagement(session -> session.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
		.authorizeHttpRequests(auth -> auth.requestMatchers("/actuator/**").permitAll()
          // USER and ADMIN can read merchants
		.requestMatchers(HttpMethod.GET, "/api/merchants/**")
		.hasAnyRole("ADMIN", "USER")
        // Only ADMIN can create merchants
		.requestMatchers(HttpMethod.POST, "/api/merchants/**")
		.hasRole("ADMIN")
		// Only ADMIN can update merchants
        .requestMatchers(HttpMethod.PUT, "/api/merchants/**")
        .hasRole("ADMIN")
        // Only ADMIN can activate or suspend merchants
		.requestMatchers(HttpMethod.PATCH,"/api/merchants/**")
		.hasRole("ADMIN")
        // Only ADMIN can delete merchants
		.requestMatchers(HttpMethod.DELETE, "/api/merchants/**")
        .hasRole("ADMIN")

        .anyRequest().denyAll()
				)
		.addFilterBefore(                    //- addFilterBefore(): JWT filter username/password authentication filter se pehle execute hoga.
				jwtAuthenticationFilter,
				UsernamePasswordAuthenticationFilter.class);
		return http.build();*/

	@Bean
	public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
		http.csrf(csrf -> csrf.disable())
				.sessionManagement(session -> session.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
				.authorizeHttpRequests(auth -> auth.requestMatchers("/actuator/**").permitAll()
				.requestMatchers("/api/admin/**").hasRole("ADMIN")
				.requestMatchers("/api/merchants/**").hasRole("ADMIN")
				.anyRequest().permitAll())
				.addFilterBefore(jwtAuthenticationFilter, UsernamePasswordAuthenticationFilter.class);

		return http.build();

	}


	}
