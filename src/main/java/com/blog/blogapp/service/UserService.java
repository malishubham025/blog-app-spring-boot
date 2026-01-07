package com.blog.blogapp.service;

import com.blog.blogapp.entity.UserEntity;
import com.blog.blogapp.repository.UserRepository;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jws;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.web.servlet.server.Session;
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
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.provisioning.UserDetailsManager;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

@Service
public class UserService implements UserDetailsManager {

    @Autowired
    UserRepository userRepository;

    @Autowired
    JWTService jwtService;
    @Autowired
    PasswordEncoder passwordEncoder;
    public Boolean checkUser(UserEntity user) {
        UserEntity userFromDB = userRepository.findByUsername(user.getUsername());
        if (userFromDB == null) return false;

        return passwordEncoder.matches(
                user.getPassword(),          // raw password
                userFromDB.getPassword()     // encoded password
        );
    }


    @Override
    public void createUser(UserDetails user) {
        try{
            UserEntity user2=userRepository.findByUsername(user.getUsername());
            if(user2!=null) throw new Exception("user exists");
            Collection<? extends GrantedAuthority> authorities = user.getAuthorities();
            List<GrantedAuthority> list = new ArrayList<>();

            for (GrantedAuthority auth : authorities) {
                list.add(new SimpleGrantedAuthority(auth.getAuthority()));
            }
            userRepository.save(new UserEntity(user.getUsername(),user.getPassword(),list));
        }
        catch (Exception e){
            System.out.println(e.getMessage());
        }
    }

    @Override
    public void updateUser(UserDetails user) {

    }

    @Override
    public void deleteUser(String username) {

    }

    @Override
    public void changePassword(String oldPassword, String newPassword) {

    }

    @Override
    public boolean userExists(String username) {
        return false;
    }

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        UserEntity user=userRepository.findByUsername(username);
        return new User(user.getUsername(),user.getPassword(),user.getRoles());
    }

    public ResponseEntity addRole(String role, HttpServletRequest request, HttpServletResponse response) throws Exception{
        String token="";
        Cookie []cookies=request.getCookies();
        for(int i=0;i<cookies.length;i++){
            if(cookies[i].getName().equals("jwt")){
                token=cookies[i].getValue();
            }
        }
        if(token.length()==0){
            return new ResponseEntity("user is not authenticated",HttpStatusCode.valueOf(400));
        }
        System.out.println("hey "+role);
        Jws<Claims> claimsJws=jwtService.validateToken(token);
        String username=claimsJws.getBody().get("username",String.class);
        UserEntity user=userRepository.findByUsername(username);
        if(user==null)throw new Exception("user does not exists");
        List<GrantedAuthority> authorities=user.getRoles();
        authorities.add(new SimpleGrantedAuthority(role));
        user.setRoles(authorities);
        userRepository.save(user);
        UserDetails userDetails =
                new User(user.getUsername(), user.getPassword(), user.getRoles());
        Authentication authentication =
                new UsernamePasswordAuthenticationToken(
                        userDetails, null, userDetails.getAuthorities());
        String newToken = jwtService.generateToken(authentication);
        Cookie cookie=new Cookie("jwt",newToken);
        response.addCookie(cookie);
        // 7. Return token
        return ResponseEntity.ok(newToken);
    }
}
