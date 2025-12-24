package com.test.EmailVerification.Utils;

import java.util.Date;

import javax.crypto.SecretKey;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import com.test.EmailVerification.Entities.User;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;

@Component
public class JwtUtils {

    @Value("${JWT.SECRET.KEY}")
    private String JwtSecretKey;

    @Value("${JWT.EXPIRATION}")
    private String expiration;

    public SecretKey GeneratedKey(){
        byte[] keybytes = Decoders.BASE64.decode(JwtSecretKey);
        return Keys.hmacShaKeyFor(keybytes);
    }

    public String GeneratedToken(User entity){

        return Jwts.builder()
                .subject(entity.getId().toString())
                .claim("id", entity.getId())
                .claim("email", entity.getEmail())
                .claim("roles", entity.getRole())
                .issuedAt(new Date())
                .expiration(new Date(System.currentTimeMillis()+1000*60*30))
                .signWith(GeneratedKey())
                .compact();
    }

    public Long GetUserFromJwt(String token){
        Claims claims = Jwts.parser()
                .verifyWith(GeneratedKey())
                .build()
                .parseSignedClaims(token)
                .getPayload();

        return Long.valueOf(claims.getSubject());
    }
}
