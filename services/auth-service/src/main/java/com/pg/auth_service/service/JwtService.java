package com.pg.auth_service.service;

import java.nio.charset.StandardCharsets;
import java.util.Date;

import javax.crypto.SecretKey;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;

@Service
public class JwtService {

	@Value("${jwt.secret}")
	private String secretkey;

	@Value("${jwt.expiration}")
	private Long expiration;

	public String generateToken(String username, String role) {
		SecretKey key = Keys.hmacShaKeyFor(secretkey.getBytes(StandardCharsets.UTF_8));

		Date now = new Date();

		return Jwts.builder().subject(username).claim("role", role).issuedAt(now)
				.expiration(new Date(now.getTime() + expiration)).signWith(key).compact();
	}

	public boolean isTokenValid(String token) {

		try {
			SecretKey key = Keys.hmacShaKeyFor(secretkey.getBytes(StandardCharsets.UTF_8));
			Jwts.parser().verifyWith(key).build().parseSignedClaims(token);
			return true;

		} catch (Exception e) {
			return false;
		}
	}

	public String extractUsername(String token)
	{
		SecretKey key = Keys.hmacShaKeyFor(secretkey.getBytes(StandardCharsets.UTF_8));
		return Jwts.parser().verifyWith(key).build().parseSignedClaims(token).getPayload().getSubject();
	}

	public String extractRole(String token)
	{
		SecretKey key = Keys.hmacShaKeyFor(secretkey.getBytes(StandardCharsets.UTF_8));
		return Jwts.parser().verifyWith(key).build().parseSignedClaims(token).getPayload().get("role",String.class);


	}



}