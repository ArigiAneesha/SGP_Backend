package com.sgp.service;

import java.time.LocalDateTime;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.sgp.dto.LoginRequest;
import com.sgp.dto.LoginResponse;
import com.sgp.entity.PasswordResetOtp;
//import com.sgp.entity.PasswordResetToken;
import com.sgp.entity.User;
import com.sgp.enums.Role;
import com.sgp.exception.CustomException;
import com.sgp.repository.PasswordResetOtpRepository;
import com.sgp.repository.UserRepository;
import com.sgp.security.JwtUtil;


@Service
public class UserService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private JwtUtil jwtUtil;
//
//    @Autowired
//    private PasswordResetTokenRepository tokenRepository;
    
    @Autowired
    private PasswordResetOtpRepository otpRepository;

    @Autowired
    private EmailService emailService;

    @Autowired
    private NotificationService notificationService;

    // =========================
    // REGISTER USER
    // =========================
    public String registerUser(User user) {

        if (userRepository.existsByEmail(user.getEmail())) {
            throw new CustomException("Email already exists!");
        }

        user.setPassword(passwordEncoder.encode(user.getPassword()));
        user.setRole(Role.ROLE_USER);
        user.setCreatedAt(LocalDateTime.now());

        userRepository.save(user);

        // ✅ ADMIN NOTIFICATION
        notificationService.notifyAdminNewUser(
                user.getFullName(),
                user.getEmail()
        );

        return "User registered successfully!";
    }

    // =========================
    // LOGIN USER
    // =========================
    public LoginResponse loginUser(LoginRequest request) {

        User user = userRepository.findByEmail(request.getEmail())
                .orElseThrow(() -> new CustomException("User not found"));

        if (!passwordEncoder.matches(request.getPassword(), user.getPassword())) {
            throw new CustomException("Invalid password");
        }

        String token = jwtUtil.generateToken(user.getEmail(), user.getRole().name());

        // ✅ ADMIN LOGIN NOTIFICATION
        notificationService.notifyAdminLogin(user.getEmail());

        return LoginResponse.builder()
                .message("Login successful")
                .email(user.getEmail())
                .role(user.getRole().name())
                .token(token)
                .build();
    }

    // =========================
    // FORGOT PASSWORD
    // =========================
    public String forgotPassword(String email) {

        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new CustomException("User not found"));

        // Delete existing OTP
        otpRepository.deleteByEmail(email);

        // Generate 6 digit OTP
        String otp = String.valueOf((int)(Math.random() * 900000) + 100000);

        PasswordResetOtp resetOtp = PasswordResetOtp.builder()
                .email(email)
                .otp(otp)
                .expiryTime(LocalDateTime.now().plusMinutes(5))
                .build();

        otpRepository.save(resetOtp);

        // Send OTP email
        String subject = "Password Reset OTP";

        String body =
                "Hello,\n\n" +
                "Your OTP for password reset is: " + otp + "\n\n" +
                "This OTP expires in 5 minutes.\n\n" +
                "If you did not request this, ignore this email.\n\n" +
                "SGP Career Portal";

        emailService.sendEmail(email, subject, body);

        return "OTP sent to your email.";
    }

    // =========================
    // RESET PASSWORD
    // =========================
    @Transactional
    public String resetPassword(String email, String otp, String newPassword) {

        PasswordResetOtp storedOtp = otpRepository.findByEmail(email)
                .orElseThrow(() -> new CustomException("OTP not found"));

        if (!storedOtp.getOtp().equals(otp)) {
            throw new CustomException("Invalid OTP");
        }

        if (storedOtp.getExpiryTime().isBefore(LocalDateTime.now())) {
            throw new CustomException("OTP expired");
        }

        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new CustomException("User not found"));

        user.setPassword(passwordEncoder.encode(newPassword));
        userRepository.save(user);

        otpRepository.deleteByEmail(email);

        return "Password reset successful.";
    }
}