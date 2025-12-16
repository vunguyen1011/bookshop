package com.thanglong.project.usecase.Service;

import com.thanglong.project.domain.ENUM.ErrorCode;
import com.thanglong.project.domain.model.ProviderModel;
import com.thanglong.project.domain.model.RoleModel;
import com.thanglong.project.domain.model.UserModel;
import com.thanglong.project.domain.repository.ProviderRepository;
import com.thanglong.project.domain.repository.RoleRepository;
import com.thanglong.project.domain.repository.UserRepository;
import com.thanglong.project.infrastructure.Security.JwtProvider;
import com.thanglong.project.usecase.DTO.Request.ActiveAccountRequest;
import com.thanglong.project.usecase.DTO.Request.LoginRequest;
import com.thanglong.project.usecase.DTO.Request.RegisterRequest;
import com.thanglong.project.usecase.DTO.Request.ResetPassword;
import com.thanglong.project.usecase.DTO.Response.TokenResponse;
import com.thanglong.project.usecase.Exception.WebErrorConfig;
import com.thanglong.project.usecase.service.MyUserDetailService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.DisabledException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.oauth2.client.authentication.OAuth2AuthenticationToken;
import org.springframework.security.oauth2.core.user.OAuth2User;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Set;

@Service
@RequiredArgsConstructor
public class AuthService {
    private final UserRepository userRepository;
    private final RoleRepository roleRepository;
    private final PasswordEncoder passwordEncoder;
    private final ProviderRepository providerRepository;
    private final EmailService emailService;
    private final RedisService redisService;
    private final AuthenticationManager authenticationManager;
    private final MyUserDetailService userDetailService;
    private final JwtProvider jwtTokenProvider;

    @Transactional
    public UserModel register(RegisterRequest request) {
        if (userRepository.existsByUsername(request.getUsername())||userRepository.existsByEmail(request.getEmail())) {
            throw new WebErrorConfig(ErrorCode.USER_ALREADY_EXISTS);
        }

        if (!request.getPassword().equals(request.getConfirmPassword())) {
            throw new WebErrorConfig(ErrorCode.PASSWORD_NOT_MATCH);
        }
        String hashedPassword = passwordEncoder.encode(request.getPassword());
        RoleModel defaultRole = roleRepository.findByName("ROLE_USER").orElseThrow(() -> new WebErrorConfig(ErrorCode.ROLE_NOT_FOUND));
        ProviderModel providerModel = providerRepository.findByName("LOCAL").orElseThrow(() -> new WebErrorConfig(ErrorCode.PROVIDER_NOT_FOUND));
        UserModel newUser = UserModel.builder().firstName(request.getFirstName()).lastName(request.getLastName()).email(request.getEmail()).username(request.getUsername()).password(hashedPassword).gender(request.isGender()).phone(request.getPhone()).isActive(false).roles(Set.of(defaultRole)).providers(Set.of(providerModel)).build();
        emailService.sendEmail(request.getEmail());// ở đây đã  được xử lý bất đồng bộ
        return userRepository.save(newUser);
    }

    public void activeAccount(ActiveAccountRequest request) {
        UserModel user = userRepository.findByEmail(request.getEmail()).orElseThrow(() -> new WebErrorConfig(ErrorCode.USER_NOT_FOUND));
        String storedOtp = redisService.getValue(request.getEmail());
        System.out.println(request.getOtp());
        System.out.println("gui tu email " + storedOtp);
        if (storedOtp == null || !storedOtp.equals(request.getOtp())) {
            throw new WebErrorConfig(ErrorCode.OTP_NOT_CORRECT);
        }
        user.setActive(true);
        userRepository.save(user);
        redisService.deleteValue(request.getEmail());
    }

    public TokenResponse authenticate(LoginRequest loginRequest) {
        try {
            authenticationManager.authenticate(
                    new UsernamePasswordAuthenticationToken(
                            loginRequest.getUsername(),
                            loginRequest.getPassword()
                    )
            );
            var userModel = userRepository.findByUsername(loginRequest.getUsername())
                    .orElseThrow(() -> new WebErrorConfig(ErrorCode.USER_NOT_FOUND));
            if (userModel.isDeleted())
                throw new WebErrorConfig(ErrorCode.USER_IS_DELETED);
            String accessToken = jwtTokenProvider.generateAccessToken(userModel);
            String refreshToken = jwtTokenProvider.generateRefreshToken(userModel);
            String tokenId = jwtTokenProvider.extractTokenId(refreshToken);
            redisService.addToken(tokenId, jwtTokenProvider.getRefreshExpiration());
            return TokenResponse.builder()
                    .accessToken(accessToken)
                    .refreshToken(refreshToken)
                    .build();
        } catch (DisabledException e) {
            throw new WebErrorConfig(ErrorCode.USER_NOT_ACTIVE); // ✅ tài khoản chưa kích hoạt
        } catch (AuthenticationException e) {
            throw new WebErrorConfig(ErrorCode.USER_NOT_FOUND); // sai username hoặc password
        }
    }


    private String getEmailFromGoogle(OAuth2AuthenticationToken oAuth2AuthenticationToken) {
        return oAuth2AuthenticationToken.getPrincipal().getAttribute("email");
    }

    public UserModel handleOauth2WithGoogle(OAuth2AuthenticationToken oAuth2AuthenticationToken) {
        String email = getEmailFromGoogle(oAuth2AuthenticationToken);
        if (userRepository.existsByEmail(email)) {
            var userModel = userRepository.findByEmail(email).orElseThrow(() -> new WebErrorConfig(ErrorCode.USER_NOT_FOUND));
            boolean alreadyLinked = userModel.getProviders().stream()
                    .anyMatch(provider -> provider.getName().equals("GOOGLE"));
            if (!alreadyLinked) {
                var googleProvider = providerRepository.findByName("GOOGLE").orElseThrow(() -> new WebErrorConfig(ErrorCode.PROVIDER_NOT_FOUND));
                userModel.getProviders().add(googleProvider);
                userRepository.save(userModel);
            }
            if (!userModel.isActive()) {
                userModel.setActive(true);
            }
            userRepository.save(userModel);
            return userModel;
        } else {
            OAuth2User principal = oAuth2AuthenticationToken.getPrincipal();
            UserModel newUser = new UserModel();
            newUser.setEmail(email);
            String googleUserId = principal.getAttribute("sub").toString();
            newUser.setUsername(googleUserId);
            newUser.setFirstName(principal.getAttribute("given_name"));
            newUser.setLastName(principal.getAttribute("family_name"));
            newUser.setActive(true);   // Kích hoạt tài khoản ngay
            // Gán vai trò mặc định, ví dụ: "USER"
            var userRole = roleRepository.findByName("ROLE_USER").orElseThrow(() -> new WebErrorConfig(ErrorCode.ROLE_NOT_FOUND));
            newUser.setRoles(Set.of(userRole));
            // Gán nhà cung cấp là "GOOGLE"
            var googleProvider = providerRepository.findByName("GOOGLE").orElseThrow(() -> new WebErrorConfig(ErrorCode.PROVIDER_NOT_FOUND));
            newUser.setProviders(Set.of(googleProvider));
            return userRepository.save(newUser);
        }
    }

    @Transactional
    public TokenResponse loginWithOAuth2(OAuth2AuthenticationToken oAuth2AuthenticationToken) {
        String registrationId = oAuth2AuthenticationToken.getAuthorizedClientRegistrationId();
        UserModel userModel;
        if ("google".equalsIgnoreCase(registrationId)) {
            userModel = handleOauth2WithGoogle(oAuth2AuthenticationToken);
        }
//        } else if ("github".equalsIgnoreCase(registrationId)) {
//            userModel = handleOauth2WithGitHub(oAuth2AuthenticationToken);
        // Thêm else if cho các provider khác ở đây (Facebook, etc.)
        else {
            throw new WebErrorConfig(ErrorCode.PROVIDER_NOT_SUPPORTED);
        }
        String accessToken = jwtTokenProvider.generateAccessToken(userModel);
        String refreshToken = jwtTokenProvider.generateRefreshToken(userModel);
        redisService.addToken(jwtTokenProvider.extractTokenId(refreshToken), jwtTokenProvider.getRefreshExpiration());
        return TokenResponse.builder()
                .accessToken(accessToken)
                .refreshToken(refreshToken)
                .build();
    }

    public TokenResponse refreshToken(String refreshToken) {
        try {
            if (!jwtTokenProvider.isTokenValid(refreshToken)) {
                throw new WebErrorConfig(ErrorCode.TOKEN_INVALID);
            }
            String tokenId = jwtTokenProvider.extractTokenId(refreshToken);
            if (redisService.getValue("freshtoken:" + tokenId) == null) {
                throw new WebErrorConfig(ErrorCode.TOKEN_REVOKED_OR_INVALID);
            }
            if (redisService.isBlackListed(tokenId)) {
                throw new WebErrorConfig(ErrorCode.TOKEN_REVOKED_OR_INVALID);
            }
            String username = jwtTokenProvider.extractUsername(refreshToken);
            UserModel userModel = userRepository.findByUsername(username)
                    .orElseThrow(() -> new WebErrorConfig(ErrorCode.USER_NOT_FOUND));

            if (userModel.isDeleted() || !userModel.isActive()) {
                throw new WebErrorConfig(ErrorCode.USER_NOT_ACTIVE);
            }

            // 5. Create new access token
            String newAccessToken = jwtTokenProvider.generateAccessToken(userModel);

            return TokenResponse.builder()
                    .accessToken(newAccessToken)
                    .refreshToken(refreshToken) // refresh token giữ nguyên
                    .build();

        } catch (Exception e) {
            throw new WebErrorConfig(ErrorCode.TOKEN_INVALID);
        }
    }


    public void logout(String refreshToken) {
        if (refreshToken == null || refreshToken.isEmpty()) {
            throw new WebErrorConfig(ErrorCode.TOKEN_INVALID);
        }
        if (!jwtTokenProvider.isTokenValid(refreshToken)) {
            throw new WebErrorConfig(ErrorCode.TOKEN_INVALID);
        }
        String tokenId = jwtTokenProvider.extractTokenId(refreshToken);
        String redisKey = "freshtoken:" + tokenId;
        if (redisService.getValue(redisKey) == null) {
            throw new WebErrorConfig(ErrorCode.TOKEN_REVOKED_OR_INVALID);
        }
        redisService.deleteValue(redisKey);
        long expiration = jwtTokenProvider.getRefreshExpiration();
        redisService.addBlacklistToken(tokenId, expiration);
    }

    @Transactional
    public void sendOtpForgetPassword(String email) {
        UserModel user = userRepository.findByEmail(email)
                .orElseThrow(() -> new WebErrorConfig(ErrorCode.USER_NOT_FOUND));

    }

    public void resetPassword(ResetPassword request) {
        UserModel user = userRepository.findByEmail(request.getEmail())
                .orElseThrow(() -> new WebErrorConfig(ErrorCode.USER_NOT_FOUND));
        user.setPassword(passwordEncoder.encode(request.getNewPassword()));
        String otp=redisService.getValue(request.getEmail());
        if(!otp.equals(request.getOtp())){
            throw new WebErrorConfig(ErrorCode.OTP_NOT_CORRECT);
        }
        userRepository.save(user);
        redisService.deleteValue(request.getNewPassword());
    }
}