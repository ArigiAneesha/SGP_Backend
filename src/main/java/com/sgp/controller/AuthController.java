package com.sgp.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.sgp.dto.ApiResponse;
import com.sgp.dto.LoginRequest;
import com.sgp.dto.LoginResponse;
import com.sgp.dto.ResetPasswordRequest;
import com.sgp.entity.User;
import com.sgp.service.UserService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    @Autowired
    private UserService userService;

    // =========================
    // REGISTER
    // =========================
    @PostMapping("/register")
    public ResponseEntity<ApiResponse<String>> register(
            @Valid @RequestBody User user) {

        String message = userService.registerUser(user);

        return ResponseEntity.ok(
                new ApiResponse<>(true, message, null)
        );
    }

    // =========================
    // LOGIN
    // =========================
    @PostMapping("/login")
    public ResponseEntity<ApiResponse<LoginResponse>> login(
            @Valid @RequestBody LoginRequest request){

        LoginResponse response = userService.loginUser(request);

        return ResponseEntity.ok(
                new ApiResponse<>(true, "Login successful", response)
        );
    }

    // =========================
    // FORGOT PASSWORD (SEND OTP)
    // =========================
    @PostMapping("/forgot-password")
    public ResponseEntity<ApiResponse<String>> forgotPassword(
            @RequestParam("email") String email) {

        String message = userService.forgotPassword(email);

        return ResponseEntity.ok(
                new ApiResponse<>(true, message, null)
        );
    }

    // =========================
    // RESET PASSWORD USING OTP
    // =========================
    @PostMapping("/reset-password")
    public ResponseEntity<ApiResponse<String>> resetPassword(
            @RequestBody ResetPasswordRequest request) {

        String message = userService.resetPassword(
                request.getEmail(),
                request.getOtp(),
                request.getNewPassword()
        );

        return ResponseEntity.ok(
                new ApiResponse<>(true, message, null)
        );
    }
}