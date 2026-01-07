package com.blog.blogapp.filters;

import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.filter.OncePerRequestFilter;

import javax.crypto.SecretKey;
import java.io.IOException;

public class JWTGenerator extends OncePerRequestFilter {

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain) throws ServletException, IOException {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        if(auth!=null && auth.isAuthenticated()==true){
            SecretKey key= Keys.hmacShaKeyFor("wdklnqddddddddddddddq2hefeqmndq,ndqkwjqkwjedqljqklwjkqewjljqwk".getBytes());
            String token=Jwts.builder().claim("username",auth.getName()).signWith(key).compact();
            response.addHeader("auth",token);
        }
        // Always continue the filter chain, even if auth is null
        filterChain.doFilter(request,response);
    }

    @Override
    protected boolean shouldNotFilter(HttpServletRequest request) throws ServletException {
        // Return true to skip filtering for /login and /signup
        if(request.getServletPath().equals("/login") || request.getServletPath().equals("/signup")) return true;
        return false;
    }
}
