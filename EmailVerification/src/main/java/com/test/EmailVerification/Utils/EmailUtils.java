package com.test.EmailVerification.Utils;

import java.time.Instant;
import java.util.Date;

import javax.crypto.SecretKey;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;

@Component
public class EmailUtils {

    @Value("${EMAIL.KEY}")
    String EmailKey;

    public SecretKey GeneratedKey() {
        byte[] keybytes = Decoders.BASE64.decode(EmailKey);
        return Keys.hmacShaKeyFor(keybytes);
    }

    public String createVerificationToken(String userId) {
        Instant now = Instant.now();

        return Jwts.builder()
                .subject(userId)
                .issuedAt(Date.from(now))
                .expiration(new Date(System.currentTimeMillis()+1000*60*30))
                .signWith(GeneratedKey())
                .compact();
    }
}
