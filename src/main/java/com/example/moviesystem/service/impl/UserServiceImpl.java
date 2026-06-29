package com.example.moviesystem.service.impl;

import com.example.moviesystem.dto.RegisterDto;
import com.example.moviesystem.entity.Role;
import com.example.moviesystem.entity.User;
import com.example.moviesystem.exception.DuplicateResourceException;
import com.example.moviesystem.exception.ResourceNotFoundException;
import com.example.moviesystem.repository.RoleRepository;
import com.example.moviesystem.repository.UserRepository;
import com.example.moviesystem.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.lang.NonNull;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Service
@RequiredArgsConstructor
@Transactional
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;
    private final RoleRepository roleRepository;
    private final PasswordEncoder passwordEncoder;

    @Override
    public User register(RegisterDto registerDto) {
        if (userRepository.existsByEmail(registerDto.getEmail())) {
            throw new DuplicateResourceException("Bu e-posta adresi ile kayıtlı bir kullanıcı zaten mevcut.");
        }
        if (userRepository.existsByUsername(registerDto.getUsername())) {
            throw new DuplicateResourceException("Bu kullanıcı adı zaten kullanımda.");
        }

        Role userRole = roleRepository.findByName("ROLE_USER")
                .orElseThrow(() -> new ResourceNotFoundException("Varsayılan kullanıcı rolü bulunamadı."));

        Set<Role> roles = new HashSet<>();
        roles.add(userRole);

        User user = User.builder()
                .username(registerDto.getUsername())
                .email(registerDto.getEmail())
                .password(passwordEncoder.encode(registerDto.getPassword()))
                .enabled(true)
                .roles(roles)
                .build();

        return userRepository.save(user);
    }

    @Override
    @Transactional(readOnly = true)
    public User findById(@NonNull String id) {
        return userRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Kullanıcı bulunamadı. ID: " + id));
    }

    @Override
    @Transactional(readOnly = true)
    public User findByUsername(String username) {
        return userRepository.findByUsername(username)
                .orElseThrow(() -> new ResourceNotFoundException("Kullanıcı bulunamadı. Kullanıcı adı: " + username));
    }

    @Override
    @Transactional(readOnly = true)
    public List<User> findAll() {
        return userRepository.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public User getProfile(String userId) {
        return findById(userId);
    }

    @Override
    public void delete(@NonNull String id) {
        if (!userRepository.existsById(id)) {
            throw new ResourceNotFoundException("Kullanıcı bulunamadı. ID: " + id);
        }
        userRepository.deleteById(id);
    }
}

