package com.blog.blogapp.securityconfig;

import com.blog.blogapp.filters.JWTValidator;
import com.blog.blogapp.service.UserService;
import com.blog.blogapp.utility.AuthProvider;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.authentication.ProviderManager;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.provisioning.UserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
import org.springframework.web.cors.CorsConfiguration;

@Configuration
public class Security {


    @Autowired
    JWTValidator jwtValidator;
    @Bean
    public SecurityFilterChain config(HttpSecurity http) throws Exception{


        http.cors(cors -> cors.configurationSource(request -> {
            CorsConfiguration config = new CorsConfiguration();
            config.addAllowedOriginPattern("*");
            config.addAllowedMethod("*");
            config.addAllowedHeader("*");
            config.setAllowCredentials(true);
            return config;
        }));


        http.authorizeHttpRequests(auth -> auth
                .requestMatchers(org.springframework.http.HttpMethod.POST, "/login").permitAll()
                .requestMatchers(org.springframework.http.HttpMethod.POST, "/signup").permitAll()
                .requestMatchers(org.springframework.http.HttpMethod.POST, "/addrole").permitAll()
                .requestMatchers("/", "/login", "/signup", "/addrole").permitAll()
                .requestMatchers("/changeWebsite").hasRole("ADMIN")
                .anyRequest().authenticated()
        );
        http.formLogin(form->form.disable());
        http.httpBasic(basic->basic.disable());
        http.csrf(csrf->csrf.disable());
//        http.addFilterAfter()

        http.addFilterBefore(jwtValidator, UsernamePasswordAuthenticationFilter.class);

        return http.build();
    }

    @Bean
    public PasswordEncoder encoder(){
        return new BCryptPasswordEncoder();
    }


    @Bean
    public AuthenticationManager manager(AuthProvider provider){
        ProviderManager manager=new ProviderManager(provider);
        return manager;
    }

    @Bean
    public AuthProvider provider(UserService service, PasswordEncoder encoder){
        return new AuthProvider(service,encoder);
    }

}
