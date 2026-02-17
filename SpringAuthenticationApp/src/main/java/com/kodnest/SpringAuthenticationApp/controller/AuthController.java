package com.kodnest.SpringAuthenticationApp.controller;


import com.kodnest.SpringAuthenticationApp.DTO.UserRequest;
import com.kodnest.SpringAuthenticationApp.service.AuthService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class AuthController {

    AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }
    @PostMapping("/login")
    public String logic(@RequestBody UserRequest userReq) {
        return authService.authUser(userReq);
    }

}
