package com.insurepro.auth.service;

import com.insurepro.auth.dto.LoginRequest;
import com.insurepro.auth.dto.LoginResponse;
import com.insurepro.auth.dto.RegisterRequest;
import com.insurepro.auth.entity.User;
import com.insurepro.auth.enums.Role;
import com.insurepro.auth.exception.AuthException;
import com.insurepro.auth.repository.UserRepository;
import com.insurepro.auth.security.JwtTokenProvider;
import jakarta.servlet.http.HttpServletRequest;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class AuthService {

    private static final Logger log =
            LoggerFactory.getLogger(AuthService.class);

    private final UserRepository userRepository;
    private final JwtTokenProvider tokenProvider;
    private final PasswordEncoder passwordEncoder;
    private final AuditService auditService;

    public AuthService(UserRepository userRepository,
                       JwtTokenProvider tokenProvider,
                       PasswordEncoder passwordEncoder,
                       AuditService auditService) {
        this.userRepository = userRepository;
        this.tokenProvider = tokenProvider;
        this.passwordEncoder = passwordEncoder;
        this.auditService = auditService;
    }

    public void register(RegisterRequest request) {

        if (userRepository.existsByEmail(request.getEmail())) {
            log.warn("Registration failed, email already exists={}", request.getEmail());
            throw new AuthException("Email already registered");
        }

        User user = new User();
        user.setName(request.getName());
        user.setAge(request.getAge());
        user.setEmail(request.getEmail());
        user.setPassword(passwordEncoder.encode(request.getPassword()));
        user.setRole(Role.POLICYHOLDER);
        user.setEnabled(true);

        userRepository.save(user);

        log.info("User registered successfully email={}", request.getEmail());
    }

    public LoginResponse login(LoginRequest request, HttpServletRequest httpReq) {

        log.info("Authentication started for email={}", request.getEmail());

        User user = userRepository.findByEmail(request.getEmail())
                .orElseThrow(() -> {
                    log.warn("Login failed, user not found email={}", request.getEmail());
                    return new AuthException("Invalid email or password");
                });

        if (!passwordEncoder.matches(request.getPassword(), user.getPassword())) {
            log.warn("Login failed, invalid password email={}", request.getEmail());
            auditService.log(
                    user.getUserId(),
                    user.getEmail(),
                    "LOGIN_FAILED",
                    httpReq
            );
            throw new AuthException("Invalid email or password");
        }

        String accessToken = tokenProvider.generateAccessToken(
                user.getUserId(),
                user.getEmail(),
                user.getRole()
        );

        String refreshToken =
                tokenProvider.generateRefreshToken(user.getEmail());

        user.setRefreshToken(passwordEncoder.encode(refreshToken));
        userRepository.save(user);

        auditService.log(
                user.getUserId(),
                user.getEmail(),
                "LOGIN_SUCCESS",
                httpReq
        );

        log.info("Login success userId={}", user.getUserId());

        return LoginResponse.builder()
                .accessToken(accessToken)
                .refreshToken(refreshToken)
                .expiresIn(tokenProvider.getExpirationSeconds())
                .userId(user.getUserId())
                .name(user.getName())
                .email(user.getEmail())
                .role(user.getRole())
                .build();
    }
}
