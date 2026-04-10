package com.vpchits.chit.controller;


import com.vpchits.chit.repository.AdminRepository;
import com.vpchits.chit.security.JwtUtil;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final AdminRepository repo;

    public AuthController(AdminRepository repo) {
        this.repo = repo;
    }

    @PostMapping("/login")
    public Map<String, String> login(@RequestBody Map<String, String> req) {

        return repo.findByUsernameAndPassword(
                        req.get("username"),
                        req.get("password"))
                .map(admin -> Map.of(
                        "token", JwtUtil.generateToken(admin.getUsername()).toString()))
                .orElseThrow(() -> new RuntimeException("Invalid login"));
    }
}