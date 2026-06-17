package com.resume.controller;

import com.resume.dto.LoginRequest;
import com.resume.dto.RegisterRequest;
import com.resume.entity.AppUser;
import com.resume.repository.UserRepository;
import com.resume.security.JwtUtil;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
public class AuthController {

    private final UserRepository repo;
    private final PasswordEncoder encoder;
    private final JwtUtil jwtUtil;

    public AuthController(
            UserRepository repo,
            PasswordEncoder encoder,
            JwtUtil jwtUtil) {

        this.repo = repo;
        this.encoder = encoder;
        this.jwtUtil = jwtUtil;
    }

    @PostMapping("/register")
    public String register(
            @RequestBody RegisterRequest request) {

        AppUser user = new AppUser(
                request.getUsername(),
                encoder.encode(request.getPassword()),
                "USER"
        );

        repo.save(user);

        return "User Registered";
    }

    @PostMapping("/login")
    public String login(
            @RequestBody LoginRequest request) {

        AppUser user =
                repo.findByUsername(
                                request.getUsername())
                        .orElseThrow();

        if (!encoder.matches(
                request.getPassword(),
                user.getPassword())) {

            return "Invalid Credentials";
        }

        return jwtUtil.generateToken(
                user.getUsername());
    }
}