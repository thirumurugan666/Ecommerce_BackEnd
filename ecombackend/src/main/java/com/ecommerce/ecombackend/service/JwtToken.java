package com.ecommerce.ecombackend.service;
import java.util.Date;

import javax.crypto.SecretKey;
import org.springframework.security.core.userdetails.UserDetails;

import org.springframework.stereotype.Component;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
@Component
public class JwtToken {
    private final SecretKey key;

    public JwtToken() {
        final String seckey = "12345678912345678912345678912345";
        this.key = Keys.hmacShaKeyFor(seckey.getBytes());
    }

    public String generateToken(String loginemail) {
       return Jwts.builder()
                  .subject(loginemail)
                  .issuedAt(new Date())
                  .expiration(new Date(System.currentTimeMillis() + 1000*60*60))
                  .signWith(key)
                  .compact();
        
    }
    public Claims getClaims(String token)
    {
        return Jwts.parser()
                    .verifyWith(key)
                    .build()
                    .parseSignedClaims(token)
                    .getPayload();
    }
    public String getUserEmail(String token)
    {
        return getClaims(token).getSubject();
    }
    public boolean ValidateToken(String Token  , UserDetails userDetailsService)
    {
        //System.out.print("inside the validate token");  
        String tokenmail = getUserEmail(Token);
         //System.out.print(userDetailsService.getUsername().equals(tokenmail)); 
        return userDetailsService.getUsername().equals(tokenmail);
    }

}
