package com.smartcity.service.impl;

import com.smartcity.dto.AuthResponse;
import com.smartcity.dto.LoginRequest;
import com.smartcity.dto.RegisterRequest;
import com.smartcity.entity.User;
import com.smartcity.exception.ResourceNotFoundException;
import com.smartcity.repository.UserRepository;
import com.smartcity.security.JwtUtils;
import com.smartcity.service.AuthService;
import com.smartcity.service.EmailService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
public class AuthServiceImpl implements AuthService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private JwtUtils jwtUtils;

    @Autowired
    private AuthenticationManager authenticationManager;

    @Autowired
    private EmailService emailService;

    @Override
    public AuthResponse login(LoginRequest request) {
        // Authenticate credentials
        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        request.getEmail(), request.getPassword())
        );

        User user = userRepository.findByEmail(request.getEmail())
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));

        // Track login time and mark online
        user.setLastLoginAt(LocalDateTime.now());
        user.setOnline(true);
        userRepository.save(user);

        // Send login notification email (async - won't block response)
        emailService.sendLoginNotification(user.getEmail(), user.getName());

        // Use requested role if provided (demo feature), else use DB role
        String role = (request.getRole() != null && !request.getRole().isEmpty())
                ? request.getRole().toUpperCase()
                : user.getRole().name();

        String token = jwtUtils.generateToken(user.getEmail(), role);

        return AuthResponse.builder()
                .token(token)
                .name(user.getName())
                .email(user.getEmail())
                .role(role)
                .message("Login successful")
                .build();
    }

    @Override
    public AuthResponse register(RegisterRequest request) {
        if (userRepository.existsByEmail(request.getEmail())) {
            throw new RuntimeException("Email already registered");
        }

        User user = User.builder()
                .name(request.getName())
                .email(request.getEmail())
                .password(passwordEncoder.encode(request.getPassword()))
                .role(User.Role.USER)
                .build();

        userRepository.save(user);

        String token = jwtUtils.generateToken(user.getEmail(), user.getRole().name());

        return AuthResponse.builder()
                .token(token)
                .name(user.getName())
                .email(user.getEmail())
                .role(user.getRole().name())
                .message("Registration successful")
                .build();
    }
}
