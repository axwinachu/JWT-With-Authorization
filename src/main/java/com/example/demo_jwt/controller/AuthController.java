package com.example.demo_jwt.controller;

import com.example.demo_jwt.dto.LoginRequest;
import com.example.demo_jwt.dto.SignupRequest;
import com.example.demo_jwt.service.AuthService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
@RequestMapping("/auth")
public class AuthController {
    private final AuthService authService;
    @PostMapping("/signup")
    public ResponseEntity<String> signup(@RequestBody SignupRequest body){
        return authService.signup(body);
    }
    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody LoginRequest body){
        return authService.login(body);
    }
}
