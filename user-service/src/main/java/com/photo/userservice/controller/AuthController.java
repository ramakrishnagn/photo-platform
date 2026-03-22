package com.photo.userservice.controller;

import com.photo.userservice.dto.LoginRequest;
import com.photo.userservice.dto.LoginResponse;
import com.photo.userservice.entity.User;
import com.photo.userservice.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
public class AuthController {

    @Autowired
    UserService service;

    @PostMapping("/signup")
    public User signup(@RequestBody User user){
        return service.register(user);
    }

    @PostMapping("/login")
    public LoginResponse login(@RequestBody LoginRequest request){

        String token =  service.login(request.email(), request.password());
        return new LoginResponse(token);
    }


}