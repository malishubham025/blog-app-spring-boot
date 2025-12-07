package com.blog.blogapp.service;

import com.blog.blogapp.entity.Blog;
import com.blog.blogapp.entity.UserEntity;
import com.blog.blogapp.repository.BlogRepository;
import com.blog.blogapp.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class BlogsService {

    @Autowired
    BlogRepository blogRepository;

    @Autowired
    UserRepository userRepository;
    public void addBlog(String username,Blog b) throws Exception{

        UserEntity user=userRepository.findByUsername(username);
        if(user==null) throw  new Exception("user does not exists");
        try {
            System.out.println(b.getContent()+" "+b.getTitle()+" "+username);
            blogRepository.save(b);
            user.addBlog(b);
            userRepository.save(user);
        }
        catch (Exception e){
            System.out.println(e.getMessage());
        }

    }

    public List<Blog> getBlogs(String username) throws Exception{

        UserEntity user=userRepository.findByUsername(username);
        if(user==null) throw  new Exception("user does not exists");
        try {
           return user.getBlogs();
        }
        catch (Exception e){
            System.out.println(e.getMessage());
            return null;
        }

    }

    public void updateBlog(String username,Blog b) throws Exception{
        UserEntity user=userRepository.findByUsername(username);
        if(user==null) throw  new Exception("user does not exists");
        try {
            blogRepository.save(b);
        }
        catch (Exception e){
            System.out.println(e.getMessage());

        }
    }


}
