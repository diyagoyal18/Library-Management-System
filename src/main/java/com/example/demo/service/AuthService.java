package com.example.demo.service;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.example.demo.entity.User;
import com.example.demo.repository.UserRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class AuthService {
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public User register(String username, String password, String role){
        return userRepository.findByUsername(username)
                .orElseGet(() -> {
                    User user = new User();
                    user.setUsername(username);
                    // store hashed password
                    user.setPassword(passwordEncoder.encode(password));
                    user.setRole(role);
                    return userRepository.save(user);
                });
    }

    public User login(String username, String password){
        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("Invalid Credentials"));
        String stored = user.getPassword();
        // If stored password looks like BCrypt (starts with $2a$ or $2b$ or $2y$), use matches
        if(stored != null && (stored.startsWith("$2a$") || stored.startsWith("$2b$") || stored.startsWith("$2y$"))) {
            if(!passwordEncoder.matches(password, stored)){
                throw new RuntimeException("Invalid Credentials");
            }
        } else {
            // legacy plaintext password: accept if equals, then upgrade to BCrypt
            if(!password.equals(stored)){
                throw new RuntimeException("Invalid Credentials");
            }
            user.setPassword(passwordEncoder.encode(password));
            userRepository.save(user);
        }
        return user;
    }

}
