package com.pg.auth_service.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.pg.auth_service.dto.LoginRequestDTO;
import com.pg.auth_service.dto.LoginResponseDTO;
import com.pg.auth_service.dto.UserRequestDTO;
import com.pg.auth_service.entity.User;
import com.pg.auth_service.service.AuthService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

	private final AuthService authService;

	public AuthController(AuthService authService) {
		this.authService = authService;
	}

	@GetMapping("/test")
	public String test() {
	    return "Authenticated successfully";
	}

	@PostMapping("/login")
	public LoginResponseDTO login(@RequestBody LoginRequestDTO request) {
	    return authService.login(request);
	}

	@PostMapping("/register")
	public User registerUser(@Valid @RequestBody UserRequestDTO request) {
			return authService.registerUser(request);
	}



}
