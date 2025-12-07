package com.blog.blogapp.controller;

import com.blog.blogapp.entity.Blog;
import com.blog.blogapp.entity.UserEntity;
import com.blog.blogapp.service.BlogsService;
import com.blog.blogapp.service.JWTService;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jws;
import io.jsonwebtoken.Jwts;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.List;

@RestController
public class Homepage {

    @Autowired
    BlogsService blogsService;

    @Autowired
    JWTService jwtService;
    @GetMapping("/")
    public String home(){
        return "Welcome to blog Application";
    }

    @PostMapping("/")
    public ResponseEntity<List<Blog>> getBlogs(String username){
        List<Blog>list=new ArrayList<>();
        try{
            list=blogsService.getBlogs(username);
        }
        catch (Exception e){
            System.out.println(e.getMessage());
            return new ResponseEntity<>(list, HttpStatusCode.valueOf(500));
        }
        return new ResponseEntity<>(list, HttpStatusCode.valueOf(200));
    }

    @PostMapping("/viewBlogs")
    public ResponseEntity<List<Blog>> viewBlog(HttpServletRequest request){
        String token="";
        Cookie[] cookies = request.getCookies();
        if (cookies != null) {
            for (Cookie c : cookies) {
                if ("jwt".equals(c.getName())) {
                    token = c.getValue();
                    break;
                }
            }
        }
        try{
            if(token.length()==0)
            {
                return new ResponseEntity<>(new ArrayList<>(), HttpStatusCode.valueOf(404));
            }
            else{
                Jws<Claims>  claimsJws=jwtService.validateToken(token);
                String username=claimsJws.getBody().get("username",String.class);

                return new ResponseEntity<>(blogsService.getBlogs(username), HttpStatusCode.valueOf(200));
            }
        }
        catch (Exception e){
            System.out.println(e.getMessage());
            return new ResponseEntity<>(new ArrayList<>(), HttpStatusCode.valueOf(500));
        }

    }
    @PostMapping("/addBlog")
    public ResponseEntity<String> addBlog(@RequestBody Blog blog, HttpServletRequest request){
        List<Blog>list=new ArrayList<>();
        String token="";
        Cookie[] cookies = request.getCookies();
        if (cookies != null) {
            for (Cookie c : cookies) {
                if ("jwt".equals(c.getName())) {
                    token = c.getValue();
                    break;
                }
            }
        }
        try{
            if(token.length()==0)
            {
                return new ResponseEntity<>("Token does not exists", HttpStatusCode.valueOf(404));
            }
            else{
                Jws<Claims>  claimsJws=jwtService.validateToken(token);
                String username=claimsJws.getBody().get("username",String.class);
                blogsService.addBlog(username,blog);
                return new ResponseEntity<>("added successfully", HttpStatusCode.valueOf(200));
            }
        }
        catch (Exception e){
            System.out.println(e.getMessage());
            return new ResponseEntity<>("server error", HttpStatusCode.valueOf(500));
        }

    }

    @PostMapping("/updateBlog")
    public ResponseEntity updateBlog(@RequestBody Blog blog, HttpServletRequest request){
        Cookie[] cookies=request.getCookies();
        String token="";
        for(Cookie c:cookies){
            if ("jwt".equals(c.getName())){
                token=c.getValue();
                break;
            }
        }
        try{
            if(token.length()==0)
            {
                return new ResponseEntity<>("Token does not exists", HttpStatusCode.valueOf(404));
            }
            else{
                Jws<Claims>  claimsJws=jwtService.validateToken(token);
                String username=claimsJws.getBody().get("username",String.class);
                blogsService.updateBlog(username,blog);
                return new ResponseEntity<>("updated successfully", HttpStatusCode.valueOf(200));
            }
        }
        catch (Exception e){
            System.out.println(e.getMessage());
            return new ResponseEntity<>("server error", HttpStatusCode.valueOf(500));
        }

    }
    @PostMapping("/changeWebsite")
    public String changeWebsite(){
            return "Hello admin";
    }
}
