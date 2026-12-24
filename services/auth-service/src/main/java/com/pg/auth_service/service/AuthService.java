package com.pg.auth_service.service;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.pg.auth_service.dto.LoginRequestDTO;
import com.pg.auth_service.dto.LoginResponseDTO;
import com.pg.auth_service.dto.UserRequestDTO;
import com.pg.auth_service.entity.User;
import com.pg.auth_service.exception.InvalidUserException;
/*import com.pg.auth_service.exception.InvalidUserException;
*/import com.pg.auth_service.repository.UserRepository;

@Service
public class AuthService {

	private final UserRepository userRepository;
	private final PasswordEncoder passwordEncoder;
	private final JwtService jwtService;

	public AuthService(UserRepository userRepository, PasswordEncoder passwordEncoder,JwtService jwtService ) {
		this.userRepository = userRepository;
		this.passwordEncoder = passwordEncoder;
		this.jwtService = jwtService;
	}

	public LoginResponseDTO login(LoginRequestDTO request) {

	    User user = userRepository.findByUsername(request.getUsername())
	            .orElseThrow(() -> new InvalidUserException("Invalid User credentials"));

	    if (!passwordEncoder.matches(request.getPassword(), user.getPassword())) {
	        throw new InvalidUserException("Invalid User credentials");
	    }

	    String token = jwtService.generateToken(
	            user.getUsername(),
	            user.getRole()
	    );

	    return new LoginResponseDTO(
	            user.getUsername(),
	            user.getRole(),
	            token
	    );
	}

	public User registerUser(UserRequestDTO request) {
		User user = new User();
		user.setUsername(request.getUsername());
		user.setPassword(passwordEncoder.encode(request.getPassword()));
		user.setRole("USER");

		return userRepository.save(user);
	}

}
