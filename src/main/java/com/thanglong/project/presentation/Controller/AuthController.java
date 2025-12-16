package com.thanglong.project.presentation.Controller;

import com.thanglong.project.domain.model.UserModel;
import com.thanglong.project.usecase.DTO.Request.*;
import com.thanglong.project.usecase.DTO.Response.ApiResponse;
import com.thanglong.project.usecase.DTO.Response.TokenResponse;
import com.thanglong.project.usecase.Service.AuthService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auths")
@RequiredArgsConstructor
public class AuthController {
    private final AuthService authService;

    @PostMapping("/user")
    public ApiResponse<UserModel> register(@RequestBody @Valid RegisterRequest request) {
        UserModel userModel = authService.register(request);
        return ApiResponse.<UserModel>builder()
                .code(200)
                .data(userModel)
                .message("Register successfully")
                .build();
    }

    @PostMapping("/active-account")
   public ApiResponse<Void> activeAccount(@RequestBody ActiveAccountRequest request) {
        authService.activeAccount(request);
        return ApiResponse.<Void>builder()
                .message("active account successfully")
                .build();
    }

    @PostMapping("/login")
   public  ApiResponse<TokenResponse> login(@RequestBody LoginRequest request) {
        return ApiResponse.<TokenResponse>builder()
                .data(authService.authenticate(request))
                .build();
    }
//    @PostMapping("/login-google")
//    ApiResponse<TokenResponse> loginWithGoogle(OAuth2AuthenticationToken oAuth2AuthenticationToken){
//        return ApiResponse.<TokenResponse>builder()
//                .data(authService.loginWithGoogle(oAuth2AuthenticationToken))
//                .build();
//    }

    @PostMapping("/refresh")
    public ApiResponse<TokenResponse> refreshToken(@RequestBody @Valid RefreshTokenRequest request) {
        TokenResponse tokenResponse = authService.refreshToken(request.getRefreshToken());
        return ApiResponse.<TokenResponse>builder()
                .data(tokenResponse)
                .message("Token refreshed successfully")
                .build();
    }

    @PostMapping("/logout")
    public ApiResponse<Void> logout(@RequestBody @Valid RefreshTokenRequest request) {
        authService.logout(request.getRefreshToken());
        return ApiResponse.<Void>builder()
                .message("Logged out successfully")
                .build();
    }

    @GetMapping("/forgot-password")
    public ApiResponse<Void> sendEmail(@RequestParam String email) {
        authService.sendOtpForgetPassword(email);
        return ApiResponse.<Void>builder()
                .message("Đã gửi otp đến email")
                .build();
    }
    @PostMapping("/reset")
    public ApiResponse<Void> resetPassword(@RequestBody ResetPassword reset){
        authService.resetPassword(reset);
        return ApiResponse.<Void>builder()
                .message("Thay đổi mật khẩu thành công")
                .build();
    }
}
