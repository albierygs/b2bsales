package dev.albierygs.b2bSales.providers;

import dev.albierygs.b2bSales.modules.auth.UserCompanyEntity;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import javax.crypto.SecretKey;
import java.time.Instant;
import java.util.Date;
import java.util.UUID;

@Component
@RequiredArgsConstructor
public class JwtProvider {

	private final SecretKey secretKey;

	@Value("${jwt.expiration}")
	private Long expiration;

	public String getTokenFromRequest(HttpServletRequest request) {
		var bearerToken = request.getHeader("Authorization");
		if (bearerToken != null && bearerToken.startsWith("Bearer ")) {
			return bearerToken.substring(7);
		}
		return null;
	}

	public UUID getUserId(String token) {
		return UUID.fromString(
				parseClaims(token).getSubject()
		);
	}

	public UUID getCompanyId(String token) {
		return UUID.fromString(
				parseClaims(token).get("companyId", String.class)
		);
	}

	public String getRole(String token) {
		return parseClaims(token)
				.get("role", String.class);
	}

	public String generateToken(UserCompanyEntity user) {
		return Jwts.builder()
		           .subject(user.getId().toString())
		           .claim("email", user.getEmail())
		           .claim("companyId", user.getCompany().getId().toString())
		           .claim("role", user.getRole().toString())
		           .issuedAt(Date.from(Instant.now()))
		           .expiration(Date.from(Instant.now().plusMillis(expiration)))
		           .signWith(secretKey)
		           .compact();

	}

	public Instant getExpiration(String token) {
		return parseClaims(token)
				.getExpiration()
				.toInstant();
	}

	private Claims parseClaims(String token) {
		return Jwts.parser()
		           .verifyWith(secretKey)
		           .build()
		           .parseSignedClaims(token)
		           .getPayload();
	}
}
