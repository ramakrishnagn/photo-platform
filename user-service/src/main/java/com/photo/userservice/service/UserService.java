package com.photo.userservice.service;

import com.photo.userservice.entity.User;
import com.photo.userservice.repository.UserRepository;
import com.photo.userservice.security.JwtUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.security.crypto.password.PasswordEncoder;
import java.util.Optional;
@Service
public class UserService {

    @Autowired
    UserRepository repository;
    @Autowired
    PasswordEncoder passwordEncoder;

    @Autowired
    JwtUtil jwtUtil;



    public User register(User user){
        user.setPassword(passwordEncoder.encode(user.getPassword()));
        return repository.save(user);
    }

    public String login(String email, String password){

        Optional<User> userOptional = repository.findByEmail(email);

        if(userOptional.isPresent()){

            User user = userOptional.get();

            if(passwordEncoder.matches(password, user.getPassword())){
                return jwtUtil.generateToken(user.getEmail());

            }

        }

        throw new RuntimeException("Invalid email or password");
    }

}