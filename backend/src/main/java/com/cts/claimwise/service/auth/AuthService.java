package com.cts.claimwise.service.auth;

import com.cts.claimwise.dto.request.auth.*;
import com.cts.claimwise.dto.response.auth.LoginResponse;
import com.cts.claimwise.dto.response.common.ApiResponse;

public interface AuthService {
    LoginResponse login(LoginRequest request);
    ApiResponse<Void> logout(String token);
    ApiResponse<Void> forgotPassword(ForgotPasswordRequest request);
    ApiResponse<Void> resetPassword(ResetPasswordRequest request);
    ApiResponse<Void> updatePassword(UpdatePasswordRequest request, String email);
}
