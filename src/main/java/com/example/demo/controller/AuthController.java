package com.example.demo.controller;

import java.util.Map;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.entity.User;
import com.example.demo.service.AuthService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
public class AuthController {
    private final AuthService authService;

    @PostMapping("/register")
    public ResponseEntity<User> register(@RequestBody Map<String,String>body){
        String username= body.get("username");
        String password= body.get("password");
                String role= body.getOrDefault("role", "USER");
                User saved = authService.register(username, password, role);
          // don't return password in API responses
          if (saved != null) saved.setPassword(null);
         return ResponseEntity.ok(saved);
    }

    @PostMapping("/login")
    public ResponseEntity<User> login(@RequestBody Map<String, String>body){
        String username=body.get("username");
        String password=body.get("password");
        User user = authService.login(username,password);
        if (user != null) user.setPassword(null);
        return ResponseEntity.ok(user);
    }
}
