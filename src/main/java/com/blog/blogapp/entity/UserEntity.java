package com.blog.blogapp.entity;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.DBRef;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.security.core.GrantedAuthority;

import java.lang.annotation.Documented;
import java.util.ArrayList;
import java.util.List;

@Document
public class UserEntity {

    @Id
    String id;

    String username;

    String password;

    List<GrantedAuthority>roles;

    @DBRef
    List<Blog>blogs=new ArrayList<>();

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public List<GrantedAuthority> getRoles() {
        return roles;
    }

    public void setRoles(List<GrantedAuthority> roles) {
        this.roles = roles;
    }

    public List<Blog> getBlogs() {
        return blogs;
    }

    public void setBlogs(List<Blog> blogs) {
        this.blogs = blogs;
    }

    public void addBlog(Blog blog){
        this.blogs.add(blog);
    }

    public UserEntity(){

    }

    public UserEntity(String username,String password,List<GrantedAuthority>authorityList){
        this.username=username;
        this.password=password;
        this.roles=authorityList;
    }

}
