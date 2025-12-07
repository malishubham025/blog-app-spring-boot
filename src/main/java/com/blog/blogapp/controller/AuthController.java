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
import org.springframework.stereotype.Component;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class AuthController {

    @Autowired
    UserService userService;
    @Autowired
    JWTService jwtService;
    @PostMapping("/login")
    public ResponseEntity login(UserEntity user, HttpServletResponse response){
        try{
            if(userService.checkUser(user)){
                String token=jwtService.generateToken(user);
                Cookie cookie=new Cookie("jwt",token);
                response.addCookie(cookie);
                return new ResponseEntity("Authentication successful ",HttpStatusCode.valueOf(200));
            }
            return new ResponseEntity("user does not exist",HttpStatusCode.valueOf(404));
        }
        catch (Exception e){

            return new ResponseEntity("Internal Server error", HttpStatusCode.valueOf(500));
        }
    }


    @PostMapping("/signup")
    public ResponseEntity signup(UserEntity user, HttpServletResponse response){
        try{
            if(userService.checkUser(user)){

                return new ResponseEntity("User exist",HttpStatusCode.valueOf(404));
            }
            else{
                userService.saveUser(user);
                String token=jwtService.generateToken(user);
                Cookie cookie=new Cookie("jwt",token);
                response.addCookie(cookie);
                return new ResponseEntity("Authentication successful ",HttpStatusCode.valueOf(200));
            }

        }
        catch (Exception e){

            return new ResponseEntity("Internal Server error", HttpStatusCode.valueOf(500));
        }
    }


}
