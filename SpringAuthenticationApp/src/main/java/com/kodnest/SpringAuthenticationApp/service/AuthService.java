package com.kodnest.SpringAuthenticationApp.service;

import com.kodnest.SpringAuthenticationApp.DTO.UserRequest;
import com.kodnest.SpringAuthenticationApp.entity.Role;
import com.kodnest.SpringAuthenticationApp.entity.User;
import com.kodnest.SpringAuthenticationApp.repository.UserRepository;
import org.springframework.stereotype.Service;

@Service
public class AuthService {

    UserRepository userRepo;

    public AuthService(UserRepository userRepo) {
        this.userRepo = userRepo;
    }

    public String authUser(UserRequest userReq) {
        User user = userRepo.findByName(userReq.getName()).orElse(null);
        if (user.getPassword().equals(userReq.getPassword())) {

            if (user.getRole() == Role.ADMIN) {
                return "Welcome ADMIN";
            } else {
                return "Welcome USER";
            }
        } else {
            return "Invalid Credentials";
        }
    }
}
