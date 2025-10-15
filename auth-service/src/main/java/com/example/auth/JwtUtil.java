package com.example.auth;

import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import java.time.Instant;
import java.util.Date;
import javax.crypto.SecretKey;

@Component public class JwtUtil {
    @Value("${JWT_SECRET:verysecret_demo_shared_key_please_change}") private String secret;
    @Value("${JWT_EXPIRY_SECONDS:3600}") private long expirySeconds;

    private SecretKey key() {
        return Keys.hmacShaKeyFor(secret.getBytes());
    }

    public String generateToken(String subject) {
        Instant now = Instant.now();
        return Jwts.builder().setSubject(subject).setIssuedAt(Date.from(now)).setExpiration(Date.from(now.plusSeconds(expirySeconds))).signWith(key(), SignatureAlgorithm.HS256).compact();
    }
}
