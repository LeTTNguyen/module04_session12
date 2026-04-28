package com.ra.security;

import com.ra.model.entity.User;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import javax.crypto.SecretKey;
import javax.crypto.spec.SecretKeySpec;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;

@Component
public class JwtProvider {
    @Value("${jwt.secret}")
    private String jwtsecret;
    @Value("${jwt.expiration}")
    private long jwtExpirationMs;

    public String generateToken(User user) {
        Date now =  new Date();
        Date expiration = new Date(System.currentTimeMillis() + jwtExpirationMs);
        Map<String,Object> claims = new HashMap<>();
        claims.put("role",user.getRole());
        return Jwts.builder()
                .claims(claims)
                .subject(user.getEmail())
                .issuedAt(now)
                .expiration(expiration)
                .signWith(getSecretKey(), SignatureAlgorithm.HS256)
                .compact();
    }
    public String generateRefreshToken(User user) {
        Date expiration = new Date(System.currentTimeMillis() + jwtExpirationMs);
        return Jwts.builder()
                .setSubject(user.getEmail())
                .setExpiration(expiration)
                .signWith(getSecretKey(),SignatureAlgorithm.HS256)
                .compact();
    }
    private SecretKey getSecretKey(){
        return Keys.hmacShaKeyFor(jwtsecret.getBytes());
    }
    public boolean validateToken(String token){
        try{
            Jwts.parser().setSigningKey(getSecretKey())
                    .build().parseClaimsJws(token);
            return true;
        }catch (Exception e){
            return false;
        }
    }

    public String getUsernameFromToken(String token){
        Claims claims = Jwts.parser()
                .setSigningKey(getSecretKey())
                .build().parseClaimsJws(token).getBody();
        return claims.getSubject();
    }
}
