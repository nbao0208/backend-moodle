package com.self.moodlebackend.services;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;
import java.security.Key;
import java.util.Date;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import java.util.function.Function;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class JwtService {
  @Value("${application.jwt.secret_key}")
  private String SECRET_KEY;

  @Value("${application.jwt.token_expired_time}")
  private long EXPIRATION_TIME;

  @Value("${application.jwt.refresh_token_expired_time}")
  private long REFRESH_TOKEN_EXPIRATION_TIME;

  private static final String ACCESS_TOKEN = "access_token:";
  private static final String REFRESH_TOKEN = "refresh_token:";
  private static final String USER_REFRESH_TOKEN = "user_refresh_token:";

  private final StringRedisTemplate redisTemplate;

  public String extractUserName(String token) {
    return extractClaim(token, Claims::getSubject);
  }

  public <TData> TData extractClaim(String token, Function<Claims, TData> claimsResolver) {
    // extract specific claim from claims
    Claims claims = this.extractAllClaims(token);
    return claimsResolver.apply(claims);
  }

  public String generateAccessToken(Map<String, Object> claims, UserDetails userDetails) {
    return this.buildToken(claims, userDetails, this.EXPIRATION_TIME);
  }

  public String generateRefreshToken(Map<String, Object> claims, UserDetails userDetails) {
    return this.buildToken(claims, userDetails, this.REFRESH_TOKEN_EXPIRATION_TIME);
  }

  private String buildToken(
      Map<String, Object> claims, UserDetails userDetails, long expirationTime) {
    return Jwts.builder()
        .setClaims(claims)
        .setSubject(userDetails.getUsername())
        .setIssuedAt(new Date(System.currentTimeMillis()))
        .setExpiration(new Date(System.currentTimeMillis() + expirationTime))
        .signWith(this.getSigningKey(), SignatureAlgorithm.HS256)
        .compact();
  }

  public void storeRefreshToken(String username, String refreshToken) {
    // save refresh token of user
    redisTemplate
        .opsForValue()
        .set(
            REFRESH_TOKEN + refreshToken,
            username,
            this.REFRESH_TOKEN_EXPIRATION_TIME,
            TimeUnit.MILLISECONDS);
    // save user using refresh token to surely make on user have one refresh token
    redisTemplate
        .opsForValue()
        .set(
            USER_REFRESH_TOKEN + username,
            refreshToken,
            this.REFRESH_TOKEN_EXPIRATION_TIME,
            TimeUnit.MILLISECONDS);
  }

  public void storeAccessToken(String username, String accessToken) {
    // save access token of user
    redisTemplate
        .opsForValue()
        .set(ACCESS_TOKEN + accessToken, username, this.EXPIRATION_TIME, TimeUnit.MILLISECONDS);
  }

  public void invalidateToken(String token) {
    String username = this.getUserNameFromToken(token, true);
    redisTemplate.delete(ACCESS_TOKEN + token);

    String refreshToken = redisTemplate.opsForValue().get(USER_REFRESH_TOKEN + username);
    if (refreshToken != null) {
      redisTemplate.delete(REFRESH_TOKEN + refreshToken);
      redisTemplate.delete(USER_REFRESH_TOKEN + username);
    }
  }

  public boolean isAccessTokenValid(String token, UserDetails userDetails) {
    return redisTemplate.hasKey(ACCESS_TOKEN + token)
        && extractUserName(token).equals(userDetails.getUsername());
  }

  public boolean isRefreshTokenValid(String token, UserDetails userDetails) {
    return redisTemplate.hasKey(REFRESH_TOKEN + token)
        && extractUserName(token).equals(userDetails.getUsername());
  }

  public boolean isAccessTokenCached(String accessToken) {
    return redisTemplate.hasKey(ACCESS_TOKEN + accessToken);
  }

  private String getUserNameFromToken(String token, boolean isAccessToken) {
    String key = isAccessToken ? ACCESS_TOKEN + token : REFRESH_TOKEN + token;
    return redisTemplate.opsForValue().get(key);
  }

  private Claims extractAllClaims(String token) {
    // extract claims by parse the token using a signing key
    return Jwts.parserBuilder()
        .setSigningKey(this.getSigningKey())
        .build()
        .parseClaimsJws(token)
        .getBody();
  }

  private Key getSigningKey() {
    // decode the secret key
    byte[] keyBytes = Decoders.BASE64.decode(SECRET_KEY);
    // signing key by using hmac sha key for 256 bits
    return Keys.hmacShaKeyFor(keyBytes);
  }
}
