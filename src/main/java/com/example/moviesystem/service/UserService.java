package com.example.moviesystem.service;

import com.example.moviesystem.dto.RegisterDto;
import com.example.moviesystem.entity.User;
import org.springframework.lang.NonNull;

import java.util.List;

public interface UserService {

    User register(RegisterDto registerDto);

    User findById(@NonNull String id);

    User findByUsername(String username);

    List<User> findAll();

    User getProfile(String userId);
    
    void delete(@NonNull String id);
}

