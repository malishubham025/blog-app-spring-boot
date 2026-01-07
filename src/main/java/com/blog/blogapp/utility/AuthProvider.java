package com.blog.blogapp.utility;

import com.blog.blogapp.service.UserService;
import com.fasterxml.jackson.annotation.JacksonAnnotationsInside;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.crypto.password.PasswordEncoder;

public class AuthProvider implements AuthenticationProvider {
    public UserService userService;
    public PasswordEncoder encoder;

    public AuthProvider(UserService service,PasswordEncoder encoder){
        this.userService=service;
        this.encoder=encoder;
    }
    @Override
    public Authentication authenticate(Authentication authentication){
        String username=authentication.getName();
        String password=String.valueOf(authentication.getCredentials());
        System.out.println("hi");
        UserDetails userDetails=userService.loadUserByUsername(username);
        if(encoder.matches(password,userDetails.getPassword())){
            return new UsernamePasswordAuthenticationToken(
                    userDetails,
                    null,
                    userDetails.getAuthorities()
            );

        }
        throw  new BadCredentialsException("Invalid username or password");

    }

    @Override
    public boolean supports(Class<?> authentication){
        return UsernamePasswordAuthenticationToken.class.isAssignableFrom(authentication);
    }

}
