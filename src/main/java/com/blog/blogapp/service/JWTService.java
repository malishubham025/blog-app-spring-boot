package com.blog.blogapp.service;

import com.blog.blogapp.entity.UserEntity;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jws;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.stereotype.Component;

import javax.crypto.SecretKey;
import java.security.Key;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

@Component
public class JWTService {

    public String generateToken(Authentication authentication){
        long now = System.currentTimeMillis();
        Date expiryDate = new Date(now + 3600000);
        SecretKey key= Keys.hmacShaKeyFor("wdklnqddddddddddddddq2hefeqmndq,ndqkwjqkwjedqljqklwjkqewjljqwk".getBytes());
        List<GrantedAuthority>list=new ArrayList<>(authentication.getAuthorities());
        List<String>authorities=new ArrayList<>();
        for(GrantedAuthority grantedAuthority:list){
            authorities.add(grantedAuthority.getAuthority());
        }
        String token=Jwts.builder().claim("username",authentication.getName()).claim("roles",authorities).signWith(key).setIssuedAt(new Date(now)).setExpiration(expiryDate).compact();
        return token;
    }

    public Jws<Claims> validateToken(String token){
        SecretKey key=Keys.hmacShaKeyFor("wdklnqddddddddddddddq2hefeqmndq,ndqkwjqkwjedqljqklwjkqewjljqwk".getBytes());
        return Jwts.parserBuilder().setSigningKey(key).build().parseClaimsJws(token);
    }
}
