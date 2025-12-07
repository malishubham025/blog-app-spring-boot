package com.blog.blogapp.repository;

import com.blog.blogapp.entity.Blog;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Component;


public interface BlogRepository extends MongoRepository<Blog,String > {


}
