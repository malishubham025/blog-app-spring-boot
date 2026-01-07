package com.blog.blogapp.filters;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

@Component
public class JWTValidator extends OncePerRequestFilter {
    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain) throws ServletException, IOException {
        Cookie[]cookies=request.getCookies();
        for(Cookie c:cookies){
            if(c.getName().equals("jwt") && c.getValue()!=null){
                Claims claims= Jwts.parserBuilder().setSigningKey("wdklnqddddddddddddddq2hefeqmndq,ndqkwjqkwjedqljqklwjkqewjljqwk".getBytes()).build().parseClaimsJws(c.getValue()).getBody();
                List<String> authorities = claims.get("roles", List.class);
                List<GrantedAuthority>authorityList=new ArrayList<>();
                for(int i=0;i<authorities.size();i++){
                    authorityList.add(new SimpleGrantedAuthority(authorities.get(i)));
                }
                for(int i=0;i<authorities.size();i++){
                    System.out.println(authorities.get(i));
                    if(authorities.get(i).equals("ROLE_ADMIN")){
                        String user=claims.get("username",String.class);
                        Authentication auth=new UsernamePasswordAuthenticationToken(user,null,authorityList);
                        SecurityContextHolder.getContext().setAuthentication(auth);
                    }
                }
            }
        }
        doFilter(request,response,filterChain);
    }
    @Override
    protected boolean shouldNotFilter(HttpServletRequest request) throws ServletException {
        // Return true to skip filtering for /login and /signup
        Cookie[]cookies=request.getCookies();
        for(Cookie c:cookies){
            if(c.getName().equals("jwt") && c.getValue()!=null){
                return false;
            }
        }
        return true;
    }
}
