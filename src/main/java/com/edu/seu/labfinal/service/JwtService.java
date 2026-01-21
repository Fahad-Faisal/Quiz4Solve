package com.edu.seu.labfinal.service;

import com.edu.seu.labfinal.model.Order;
import com.edu.seu.labfinal.model.User;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Configuration;
import org.springframework.stereotype.Service;

import javax.crypto.SecretKey;
import java.nio.charset.StandardCharsets;
import java.util.Date;
import java.util.Map;
@Service
@Configuration
@RequiredArgsConstructor
public class JwtService {
    @Value("${jwt.secretkey}")
    private String secretkey;

    public  SecretKey getSecretKey(){
        return Keys.hmacShaKeyFor(secretkey.getBytes(StandardCharsets.UTF_8));
    }
//    private SecretKey key= Keys.hmacShaKeyFor(secretkey.getBytes(StandardCharsets.UTF_8));

    public String getAccessToken(User user){
        return Jwts.builder()
                .signWith(getSecretKey())
                .subject(order.getCustomerName())
                .claims(Map.of("role","admin"))
                .issuedAt(new Date(System.currentTimeMillis()))
                .expiration(new Date(System.currentTimeMillis()+5000))
                .compact();
    }

    public Claims parseToken(String token){
        return  Jwts.parser()
                .verifyWith(getSecretKey())
                .build()
                .parseSignedClaims(token)
                .getPayload();
    }
    public String getCustomerName(String token){
        return parseToken(token).getSubject();
    }
    public String getClaims(String token){
        return parseToken(token).get("role",String.class);
    }



}
