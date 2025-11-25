package com.example.demo_jwt.service;

import com.example.demo_jwt.dto.LoginRequest;
import com.example.demo_jwt.dto.SignupRequest;
import com.example.demo_jwt.exception.RuntimeExceptions;
import com.example.demo_jwt.exception.ValidationException;
import com.example.demo_jwt.model.User;
import com.example.demo_jwt.repository.UserRepository;
import com.example.demo_jwt.security.JwtUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Map;

@Service
@RequiredArgsConstructor
public class AuthService {
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtUtil jwtUtil;
    public ResponseEntity<String> signup(SignupRequest body) {
        var user=userRepository.findByEmail(body.getEmail());
        if(user.isPresent()){
            return new ResponseEntity<>("sorry already have a account", HttpStatus.BAD_REQUEST);
        }
        User newUSer=User.builder().email(body.getEmail()).password(passwordEncoder.encode(body.getPassword())).role("ROLE_"+body.getRole().toUpperCase()).build();
        userRepository.save(newUSer);
        return new ResponseEntity<>("account created successfully",HttpStatus.OK);
    }

    public ResponseEntity<?> login(LoginRequest body) {
        var user=userRepository.findByEmail(body.getEmail());
        if(user.isEmpty()){
            return new ResponseEntity<>(new RuntimeExceptions("no user found"),HttpStatus.INTERNAL_SERVER_ERROR);
        }
        if(passwordEncoder.matches(body.getPassword(),user.get().getPassword())){
            return new ResponseEntity<>(Map.of("token",jwtUtil.generateToken(body.getEmail(),user.get().getRole())),HttpStatus.OK);
        }
        return new ResponseEntity<>(new ValidationException("invalid credential"),HttpStatus.BAD_REQUEST);
    }
}
