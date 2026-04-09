package com.insurepro.auth.security;

import com.insurepro.auth.config.JwtConfig;
import com.insurepro.auth.enums.Role;
import io.jsonwebtoken.*;
import io.jsonwebtoken.security.Keys;
import org.springframework.stereotype.Component;

import javax.crypto.SecretKey;
import java.nio.charset.StandardCharsets;
import java.util.Date;

@Component
public class JwtTokenProvider {

	private final JwtConfig jwtConfig;

	public JwtTokenProvider(JwtConfig jwtConfig) {
		this.jwtConfig = jwtConfig;
	}

	private SecretKey signingKey() {
		return Keys.hmacShaKeyFor(jwtConfig.getSecret().getBytes(StandardCharsets.UTF_8));
	}
	

public String generateAdminToken(String username) {
    return Jwts.builder()
            .subject(username)
            .claim("role", Role.ADMIN.name())
            .issuedAt(new Date())
            .expiration(new Date(System.currentTimeMillis() + jwtConfig.getExpiration()))
            .signWith(signingKey())
            .compact();
}
	
	public String generateAccessToken(Long userId, String email, Role role) {
		return Jwts.builder().subject(email).claim("userId", userId).claim("role", role.name()).issuedAt(new Date())
				.expiration(new Date(System.currentTimeMillis() + jwtConfig.getExpiration())).signWith(signingKey())
				.compact();
	}

	public String generateRefreshToken(String email) {
		return Jwts.builder().subject(email).issuedAt(new Date())
				.expiration(new Date(System.currentTimeMillis() + jwtConfig.getRefreshExpiration()))
				.signWith(signingKey()).compact();
	}

	public Claims parseToken(String token) {
		return Jwts.parser().verifyWith(signingKey()).build().parseSignedClaims(token).getPayload();
	}

	public boolean validateToken(String token) {
		try {
			parseToken(token);
			return true;
		} catch (JwtException | IllegalArgumentException e) {
			return false;
		}
	}

	public String getEmailFromToken(String token) {
		return parseToken(token).getSubject();
	}

	public long getExpirationSeconds() {
		return jwtConfig.getExpiration() / 1000;
	}
}