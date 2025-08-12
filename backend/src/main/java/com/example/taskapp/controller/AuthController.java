package com.example.taskapp.controller;

import com.example.taskapp.model.User;
import com.example.taskapp.repository.UserRepository; // updated import
import com.example.taskapp.security.JwtUtils;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final UserRepository userRepo;
    private final PasswordEncoder encoder;
    private final JwtUtils jwt;

    public AuthController(UserRepository userRepo, PasswordEncoder encoder, JwtUtils jwt) {
        this.userRepo = userRepo;
        this.encoder = encoder;
        this.jwt = jwt;
    }

    @PostMapping("/register")
    public ResponseEntity<?> register(@RequestBody Map<String, String> body) {
        if (userRepo.findByEmail(body.get("email")).isPresent())
            return ResponseEntity.badRequest().body(Map.of("error", "email exists"));

        User u = new User(body.get("username"), body.get("email"),
                encoder.encode(body.get("password")), "USER");
        userRepo.save(u);
        return ResponseEntity.ok(Map.of("message", "registered"));
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody Map<String, String> body) {
        var user = userRepo.findByEmail(body.get("email"));
        if (user.isEmpty())
            return ResponseEntity.status(401).body(Map.of("error", "invalid"));

        if (!encoder.matches(body.get("password"), user.get().getPassword()))
            return ResponseEntity.status(401).body(Map.of("error", "invalid"));

        String token = jwt.generateToken(user.get().getUsername());
        return ResponseEntity.ok(Map.of(
                "token", token,
                "username", user.get().getUsername(),
                "role", user.get().getRole()
        ));
    }
}
