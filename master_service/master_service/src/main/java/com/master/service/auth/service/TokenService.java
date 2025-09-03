package com.master.service.auth.service;

import io.jsonwebtoken.*;
import io.jsonwebtoken.security.Keys;
import org.springframework.stereotype.Service;

import java.security.Key;
import java.util.Date;

@Service
public class TokenService {

    private static final String SECRET_KEY = "SuperSecretKeyForJwtGeneration123456";
    public static final long ACCESS_TOKEN_VALIDITY_MILLIS = 1000 * 60 * 15; // 15 minutes
    public static final long REFRESH_TOKEN_VALIDITY_MILLIS = 1000 * 60 * 60 * 24 * 7; // 7 days

    public static final int ACCESS_TOKEN_VALIDITY_SECONDS = (int) (ACCESS_TOKEN_VALIDITY_MILLIS / 1000);

    private Key getSigningKey() {
        return Keys.hmacShaKeyFor(SECRET_KEY.getBytes());
    }

    public String generateAccessToken(String username) {
        return generateToken(username, ACCESS_TOKEN_VALIDITY_MILLIS, "access");
    }

    public String generateRefreshToken(String username) {
        return generateToken(username, REFRESH_TOKEN_VALIDITY_MILLIS, "refresh");
    }

    private String generateToken(String username, long validity, String tokenType) {
        return Jwts.builder()
                .setSubject(username)
                .claim("token_type", tokenType)
                .setIssuedAt(new Date())
                .setExpiration(new Date(System.currentTimeMillis() + validity))
                .signWith(getSigningKey(), SignatureAlgorithm.HS256)
                .compact();
    }

    public Jws<Claims> parseToken(String token) {
        return Jwts.parserBuilder()
                .setSigningKey(getSigningKey())
                .build()
                .parseClaimsJws(token);
    }

    public String extractUsername(String token) {
        return parseToken(token).getBody().getSubject();
    }

    public String extractTokenType(String token) {
        return parseToken(token).getBody().get("token_type", String.class);
    }
}