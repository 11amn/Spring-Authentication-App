package com.kodnest.SpringAuthenticationApp.repository;

import com.kodnest.SpringAuthenticationApp.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Integer> {

    Optional<User> findByName(String name);

}
