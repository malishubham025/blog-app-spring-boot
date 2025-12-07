package com.blog.blogapp.service;

import com.blog.blogapp.entity.UserEntity;
import com.blog.blogapp.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserService {

    @Autowired
    UserRepository userRepository;

    public Boolean checkUser(UserEntity user) throws Exception{
        UserEntity userFromDB=userRepository.findByUsername(user.getUsername());
        if (userFromDB != null && user.getPassword().equals(userFromDB.getPassword())) {
            return true;
        }
        return false;
    }

    public void saveUser(UserEntity user) throws Exception{
        try{
            UserEntity user2=userRepository.findByUsername(user.getUsername());
            if(user2!=null) throw new Exception("user exists");
            user.setRoles(List.of(new SimpleGrantedAuthority("user")));
            userRepository.save(user);
        }
        catch (Exception e){
            System.out.println(e.getMessage());
        }
    }
}
