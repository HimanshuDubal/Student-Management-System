package com.student.management.utils;

import java.util.Date;
import java.util.HashMap;
import java.util.Map;

import javax.crypto.SecretKey;

import org.bson.types.ObjectId;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Component;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;

@Component
public class JwtUtil {

	@Value("${jwt.security_key}")
	private String SECRET_KEY;
	
	private static final long JWT_EXPIRATION_MS = 7L * 24 * 60 * 60 * 1000; 
	
	private SecretKey getSigningKey() {
		return Keys.hmacShaKeyFor(SECRET_KEY.getBytes());
	}
	
	private String createToken(Map<String, Object> claims, String subject) {
		return Jwts.builder()
				.claims(claims)
				.subject(subject)
				.header().empty().add("typ", "JWT")
				.and()
				.issuedAt(new Date(System.currentTimeMillis()))
				.expiration(new Date(System.currentTimeMillis() + JWT_EXPIRATION_MS))
				.signWith(getSigningKey())
				.compact();
	}
	
	public String generateToken(UserDetails userdetails) {
		Map<String, Object> claims = new HashMap<>();
		claims.put(
				"role",
				userdetails.getAuthorities()
				.iterator()
				.next()
				.getAuthority());
		return createToken(claims,userdetails.getUsername());
	}
	
	public String extractUsername(String token) {
		return extractAllClaims(token).getSubject();
	}
	
	private Claims extractAllClaims(String token) {
		return Jwts.parser()
				.verifyWith(getSigningKey())
				.build()
				.parseSignedClaims(token)
				.getPayload();
	}
	
	public Boolean validateToken(String token,UserDetails userDetails) {
		final String username = extractUsername(token);
		return (username.equals(userDetails.getUsername()))
				&& !isTokenexpired(token);
	}
	
	private Boolean isTokenexpired(String token) {
		return extractExpiration(token).before(new Date());
	}
	
	public Date extractExpiration(String token) {
		return extractAllClaims(token).getExpiration();
	}

}
