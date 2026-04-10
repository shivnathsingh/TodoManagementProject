package com.example.NewToDoMangement.security;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Component;

import java.security.Key;
import java.util.Base64;
import java.util.Date;

@Component
public class JwtTokenProvider {

    @Value("${app.jwt-secret}")
    private String jwtSecret;
    @Value("${app.jwt-expiration-milliseconds}")
    private long jwtExpirationDate;
    // Method to generate Token

    public String generateToken(Authentication authentication)
    {
        String username=authentication.getName();
        Date current = new Date();
        Date expiration=new Date(current.getTime()+jwtExpirationDate);
        String token= Jwts.builder().
                setSubject(username).
                setIssuedAt(current).
                setExpiration(expiration).
                signWith(key()).compact();
                return token;
    }
    private Key key() {
        return Keys.hmacShaKeyFor(
                Decoders.BASE64URL.decode(jwtSecret)
        );
    }
    // Method to fetch user details based on the token
    public String getUserName(String token)
    {
        Claims claims=Jwts.parser().
                setSigningKey(key()).
                build().
                parseClaimsJws(token).
                getBody();

        String userName=claims.getSubject();
        return userName;
    }
    // Method to validate token
    public boolean validate(String  token)
    {
        Jwts.parser().
                setSigningKey(key()).
                build().
                parse(token);
        return true;
    }
}
