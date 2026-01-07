package com.blog.blogapp.controller;


import com.blog.blogapp.entity.Blog;
import com.blog.blogapp.entity.UserEntity;
import com.blog.blogapp.service.JWTService;
import com.blog.blogapp.service.UserService;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Objects;

@RestController
public class AuthController {

    @Autowired
    UserService userService;
    @Autowired
    JWTService jwtService;
    @Autowired
    AuthenticationManager authenticationManager;

    @Autowired
    PasswordEncoder encoder;
    @PostMapping("/login")
    public ResponseEntity login(@RequestBody UserEntity user, HttpServletResponse response){
        try{

            Authentication auth = authenticationManager.authenticate(
                    new UsernamePasswordAuthenticationToken(user.getUsername(), user.getPassword())
            );
            SecurityContextHolder.getContext().setAuthentication(auth);

            String token = jwtService.generateToken(auth);
            Cookie cookie=new Cookie("jwt",token);
            response.addCookie(cookie);
            return new ResponseEntity("Authentication successful ",HttpStatusCode.valueOf(200));
        }
        catch (Exception e){

            return new ResponseEntity("Internal Server error", HttpStatusCode.valueOf(500));
        }
    }


    @PostMapping("/signup")
    public ResponseEntity signup(@RequestBody UserEntity user, HttpServletResponse response){
        try{
            if(userService.checkUser(user)){

                return new ResponseEntity("User exist",HttpStatusCode.valueOf(404));
            }
            else{

                UserDetails userDetails=new User(user.getUsername(),encoder.encode(user.getPassword()), List.of(new SimpleGrantedAuthority("ROLE_USER")));
                userService.createUser(userDetails);
                Authentication auth =
                        authenticationManager.authenticate(
                                new UsernamePasswordAuthenticationToken(
                                        user.getUsername(),
                                        user.getPassword()
                                )
                        );

                String token=jwtService.generateToken(auth);
                Cookie cookie=new Cookie("jwt",token);
                response.addCookie(cookie);
                return new ResponseEntity("Authentication successful ",HttpStatusCode.valueOf(200));
            }

        }
        catch (Exception e){

            return new ResponseEntity("Internal Server error", HttpStatusCode.valueOf(500));
        }
    }

    @PostMapping("/addrole")
    public ResponseEntity addRole(@RequestBody Object role, HttpServletRequest request, HttpServletResponse response) throws Exception
    {
        try
        {
            System.out.println(role);

            HashMap<String,String> role2=(HashMap<String,String>)role;
            return userService.addRole(role2.get("role"),request,response);
        }
        catch (Exception e){
            return new ResponseEntity<>(e.getMessage(),HttpStatusCode.valueOf(500));
        }
    }

}
