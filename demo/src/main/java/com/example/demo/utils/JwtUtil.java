package com.example.demo.utils;


import io.jsonwebtoken.JwtException;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;
import org.springframework.stereotype.Component;

import java.security.Key;
import java.util.Date;

import static java.nio.charset.StandardCharsets.UTF_8;

@Component
public class JwtUtil {
    private final String secret="Like share and subscribe Code-Io,welcome to new coding channel,we teach coding";
    private final long expiration = 1000*60*5;
    private final Key secretKey= Keys.hmacShaKeyFor(secret.getBytes(UTF_8));

    public String generateToken(String email){
        return Jwts.builder()
                   .setSubject(email)
                   .setIssuedAt(new Date(System.currentTimeMillis()))
                   .setExpiration(new Date(System.currentTimeMillis() + expiration))
                   .signWith(secretKey, SignatureAlgorithm.HS256)
                   .compact();


    }

    public String extractEmail(String token){
        return Jwts.parserBuilder()
                .setSigningKey(secretKey)
                .build()
                .parseClaimsJws(token)
                .getBody()
                .getSubject();
    }

    public boolean validateJwtToken(String token){
        try{
              extractEmail(token);
              return true;
        }catch(JwtException exception){
            return false;
        }
    }

}





