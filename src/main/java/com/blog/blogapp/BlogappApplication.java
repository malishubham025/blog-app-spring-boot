package com.blog.blogapp;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;


@SpringBootApplication
public class BlogappApplication {

	public static void main(String[] args) {
		System.out.println("Scanning packages from: " + BlogappApplication.class.getPackage().getName());
		SpringApplication.run(BlogappApplication.class, args);

	}

}
