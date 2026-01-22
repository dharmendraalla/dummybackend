package com.cts.claimwise.service.auth;

import com.cts.claimwise.dto.request.auth.*;
import com.cts.claimwise.dto.response.auth.LoginResponse;
import com.cts.claimwise.dto.response.common.ApiResponse;
import com.cts.claimwise.entity.User;
import com.cts.claimwise.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.UUID;

@Service
@RequiredArgsConstructor
@Slf4j
@Transactional
public class AuthServiceImpl implements AuthService {
    
    private final UserRepository userRepository;
    
    @Override
    public LoginResponse login(LoginRequest request) {
        User user = userRepository.findByEmail(request.getEmail())
                .orElseThrow(() -> new RuntimeException("Invalid credentials"));
        
        // For demo: Simple password check (use BCryptPasswordEncoder in production)
        if (!request.getPassword().equals(user.getPassword())) {
            throw new RuntimeException("Invalid credentials");
        }
        
        if (!user.getIsActive()) {
            throw new RuntimeException("Account is deactivated");
        }
        
        // Generate token (simplified for demo)
        String token = "demo-jwt-token-" + UUID.randomUUID().toString();
        
        log.info("User logged in: {}", user.getEmail());
        
        return LoginResponse.builder()
                .token(token)
                .tokenType("Bearer")
                .email(user.getEmail())
                .role(user.getRole().name())
                .policyholderId(user.getPolicyholderId())
                .firstName(user.getFirstName())
                .lastName(user.getLastName())
                .build();
    }
    
    @Override
    public ApiResponse<Void> logout(String token) {
        // Token invalidation logic here (e.g., blacklist token)
        log.info("User logged out with token: {}", token);
        return ApiResponse.success(null, "Logged out successfully");
    }
    
    @Override
    public ApiResponse<Void> forgotPassword(ForgotPasswordRequest request) {
        User user = userRepository.findByEmail(request.getEmail())
                .orElseThrow(() -> new RuntimeException("User not found with email: " + request.getEmail()));
        
        // Generate reset token
        String resetToken = UUID.randomUUID().toString();
        user.setResetToken(resetToken);
        user.setResetTokenExpiry(LocalDateTime.now().plusHours(1));
        userRepository.save(user);
        
        // In production: Send reset email with link containing token
        log.info("Password reset token generated for: {} - Token: {}", request.getEmail(), resetToken);
        
        return ApiResponse.success(null, "Password reset link sent to your email. Token: " + resetToken);
    }
    
    @Override
    public ApiResponse<Void> resetPassword(ResetPasswordRequest request) {
        User user = userRepository.findByResetToken(request.getToken())
                .orElseThrow(() -> new RuntimeException("Invalid or expired reset token"));
        
        if (user.getResetTokenExpiry().isBefore(LocalDateTime.now())) {
            throw new RuntimeException("Reset token has expired");
        }
        
        // Update password (use BCrypt in production)
        user.setPassword(request.getNewPassword());
        user.setResetToken(null);
        user.setResetTokenExpiry(null);
        userRepository.save(user);
        
        log.info("Password reset successfully for: {}", user.getEmail());
        
        return ApiResponse.success(null, "Password reset successfully");
    }
    
    @Override
    public ApiResponse<Void> updatePassword(UpdatePasswordRequest request, String email) {
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));
        
        if (!user.getPassword().equals(request.getCurrentPassword())) {
            throw new RuntimeException("Current password is incorrect");
        }
        
        user.setPassword(request.getNewPassword());
        userRepository.save(user);
        
        log.info("Password updated successfully for: {}", email);
        
        return ApiResponse.success(null, "Password updated successfully");
    }
}
