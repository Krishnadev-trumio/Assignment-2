package com.trumio.Assignment_2.service;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;

import java.security.Key;
import java.util.Date;
import java.util.function.Function;


@Service
public class JWTService {

    @Value("${jwt.secretKey}")
    private String secret_key;

    @Value("${jwt.security_time}")
    private Long expiration_time;

    public String generateToken(UserDetails userDetails){
        return Jwts
                .builder()
                .subject(userDetails.getUsername())
                .issuedAt(new Date())
                .expiration(new Date(System.currentTimeMillis()+expiration_time))
                .signWith(getSignInkey())
                .compact();

    }

    public <T> T extractClaim(String token, Function<Claims, T> resolver) {
        Claims claims = extractAllClaims(token);
        return resolver.apply(claims);
    }

    private Claims extractAllClaims(String token) {
        return Jwts.parser()
                .setSigningKey(getSignInkey())
                .build()
                .parseClaimsJws(token)
                .getBody();
    }

    public boolean isTokenExpired(String token) {
        return extractClaim(token, Claims::getExpiration).before(new Date());
    }

    public boolean tokenIsvalid(String token , UserDetails userDetails){
        if (!isTokenExpired(token) && userDetails.getUsername().equals(getName(token))){
            return true;
        }
        else{
            return false;
        }
    }

    public String getName(String token){
        return extractClaim(token , Claims::getSubject);
    }

    public Key getSignInkey(){
        return Keys.hmacShaKeyFor(secret_key.getBytes());
    }
}
