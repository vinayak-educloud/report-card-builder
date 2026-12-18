package com.example.pdfpoc.controller;

import com.example.pdfpoc.dto.ApiResponse;
import com.example.pdfpoc.model.UserEntity;
import com.example.pdfpoc.repository.UserRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final UserRepository userRepository;

    public AuthController(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @PostMapping("/login")
    public ResponseEntity<ApiResponse<Map<String, Object>>> login(@RequestBody Map<String, String> payload) {
        String email = payload.get("email");
        String password = payload.get("password");

        if (email == null || email.trim().isEmpty()) {
            return ResponseEntity.badRequest().body(ApiResponse.error("Email is required"));
        }

        Optional<UserEntity> userOpt = userRepository.findByEmail(email);
        UserEntity user = userOpt.orElseGet(() -> {
            UserEntity newUser = new UserEntity(1L, email, password, "Admin", "User", "ADMIN");
            return userRepository.save(newUser);
        });

        Map<String, Object> data = new HashMap<>();
        data.put("token", "jwt_token_sample_" + System.currentTimeMillis());
        data.put("user", user);

        return ResponseEntity.ok(ApiResponse.success("Login successful", data));
    }

    @GetMapping("/me")
    public ResponseEntity<ApiResponse<Map<String, Object>>> me() {
        Map<String, Object> user = new HashMap<>();
        user.put("id", 1L);
        user.put("email", "admin@school.com");
        user.put("firstName", "Admin");
        user.put("lastName", "User");
        user.put("role", "ADMIN");
        user.put("organizationId", 1L);

        return ResponseEntity.ok(ApiResponse.success("User profile fetched", user));
    }
}
