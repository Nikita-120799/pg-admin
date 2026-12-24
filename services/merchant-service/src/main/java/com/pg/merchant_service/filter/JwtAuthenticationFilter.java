package com.pg.merchant_service.filter;

import java.io.IOException;

import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import com.pg.merchant_service.service.JwtService;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

//This filter validates the JWT token,
//extracts username and role,
//creates an Authentication object,
//and stores it in SecurityContextHolder.

@Component
public class JwtAuthenticationFilter extends OncePerRequestFilter {

	private final JwtService jwtService;

	public JwtAuthenticationFilter(JwtService jwtService) {
		this.jwtService = jwtService;
	}

	@Override
	protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain)
			throws ServletException, IOException {

		String header = request.getHeader("Authorization");

		if (header != null && header.startsWith("Bearer ")) {
			String token = header.substring(7);
		    System.out.println("TOKEN VALID: " + jwtService.isTokenValid(token));

			if (jwtService.isTokenValid(token)) {
				String username = jwtService.extractUsername(token);
				String role = jwtService.extractRole(token);
				UsernamePasswordAuthenticationToken authentication = new UsernamePasswordAuthenticationToken(username,
						null, java.util.List.of(new SimpleGrantedAuthority("ROLE_" + role)));
				SecurityContextHolder.getContext().setAuthentication(authentication);

				System.out.println("METHOD: " + request.getMethod());
				System.out.println("URI: " + request.getRequestURI());
				System.out.println("USERNAME: " + username);
				System.out.println("ROLE: " + role);
				System.out.println("AUTHENTICATION: "
				        + SecurityContextHolder.getContext().getAuthentication());
			}
		}

		filterChain.doFilter(request, response);
	}
}
