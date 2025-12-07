package com.blog.blogapp.securityconfig;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.web.cors.CorsConfiguration;

@Configuration
public class Security {


    @Bean
    public SecurityFilterChain config(HttpSecurity http) throws Exception{


        http.cors(cors->cors.configurationSource(request -> {
            CorsConfiguration configuration=new CorsConfiguration();
            configuration.addAllowedOriginPattern("*");
            configuration.addAllowedMethod("*");
            configuration.setAllowCredentials(true);
            return configuration;
        }));
        http.formLogin(form->form.disable());
        http.httpBasic(basic->basic.disable());
//        http.authorizeHttpRequests(request->request.requestMatchers("/changeWebsite").hasAnyRole("admin"));
        http.csrf(csrf->csrf.disable());


        return http.build();
    }
}
