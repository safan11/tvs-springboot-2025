package com.tvs.controller;

import org.springframework.web.bind.annotation.*;

import com.tvs.util.JwtUtil;

import org.springframework.http.ResponseEntity;
import org.springframework.beans.factory.annotation.Autowired;

@RestController
@RequestMapping("/auth")
public class AuthController {

    @Autowired
    private JwtUtil jwtUtil;

       
    
    // Dummy login (normally check from DB)
    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestParam String username,
                                   @RequestParam String password) {
        // Simple hardcoded validation
        if ("admin".equals(username) && "password1".equals(password)) {
            String token = jwtUtil.generateToken(username, "ADMIN");
            return ResponseEntity.ok("TOKEN: " + token);
        } 
        else if ("user".equals(username) && "password2".equals(password)) {
            String token = jwtUtil.generateToken(username, "USER");
            return ResponseEntity.ok("TOKEN: " + token);
        } else {
            return ResponseEntity.badRequest().body("Invalid credentials");
        }
    }
}
