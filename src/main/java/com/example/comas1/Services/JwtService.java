package com.example.comas1.Services;
import java.nio.charset.StandardCharsets;
import java.util.Date;

import javax.crypto.SecretKey;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import com.example.comas1.Dtos.Responses.UserResponse;
import com.example.comas1.Entities.User;

import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
@Service
public class JwtService {
  private final SecretKey key;
  private final Long expiry;
    
  public JwtService(@Value("${jwt.secret}") String secret,
    @Value("${jwt.expiry}") Long expiry) {
    this.key = Keys.hmacShaKeyFor(secret.getBytes(StandardCharsets.UTF_8));
    this.expiry = expiry;
  }
  public String generateToken(User user) {
        Date now = new Date();
    return Jwts.builder()
      .subject(user.getId().toString())
      .claim("user", new UserResponse(user.getId(),user.getUsername(), user.getEmail()))
      .issuedAt(now)
      .expiration(new Date(now.getTime() + expiry))
      .signWith(key)
      .compact();
  }
}
