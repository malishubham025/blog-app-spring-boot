package com.blog.blogapp;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.mongodb.repository.config.EnableMongoRepositories;

//@SpringBootApplication
// Source - https://stackoverflow.com/a
// Posted by Eka Rudianto, modified by community. See post 'Timeline' for change history
// Retrieved 2025-12-20, License - CC BY-SA 3.0

@SpringBootApplication
@EnableMongoRepositories(basePackages = "com.blog.blogapp.repository")
public class BlogappApplication {

	public static void main(String[] args) {
		SpringApplication.run(BlogappApplication.class, args);
	}
}

