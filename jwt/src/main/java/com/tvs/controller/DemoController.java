package com.tvs.controller;

import org.springframework.web.bind.annotation.*;

import com.tvs.util.JwtUtil;

import org.springframework.beans.factory.annotation.Autowired;

@RestController
@RequestMapping("/api")
public class DemoController {

    @Autowired
    private JwtUtil jwtUtil;

    // Example of endpoint requiring ADMIN role
    @GetMapping("/add")
    public String adminAccess(@RequestHeader("Authorization") String authHeader) {
        String token = authHeader.substring(7); // remove "Bearer "
        if (jwtUtil.validateToken(token) && "ADMIN".equals(jwtUtil.extractRole(token))) {
            return "Welcome ADMIN! You have access.";
        }
        return "Access Denied!";
    }

    // Example of endpoint requiring USER role
    @GetMapping("/view")
    public String userAccess(@RequestHeader("Authorization") String authHeader) {
        String token = authHeader.substring(7);
        if (jwtUtil.validateToken(token) && "USER".equals(jwtUtil.extractRole(token))) {
            return "Welcome USER! You have access.";
        }
        return "Access Denied!";
    }
}
