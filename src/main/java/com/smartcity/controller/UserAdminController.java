package com.smartcity.controller;

import com.smartcity.dto.AdminEmailRequest;
import com.smartcity.dto.ApiResponse;
import com.smartcity.dto.UserSummaryDTO;
import com.smartcity.entity.User;
import com.smartcity.exception.ResourceNotFoundException;
import com.smartcity.repository.UserRepository;
import com.smartcity.service.EmailService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/admin/users")
@CrossOrigin(origins = "*")
@RequiredArgsConstructor
@PreAuthorize("hasRole('ADMIN')")
@Slf4j
public class UserAdminController {

    private final UserRepository userRepository;
    private final EmailService emailService;

    /** Get all registered users */
    @GetMapping
    public ResponseEntity<ApiResponse<List<UserSummaryDTO>>> getAllUsers() {
        List<UserSummaryDTO> users = userRepository.findAll().stream()
                .map(this::toDTO)
                .collect(Collectors.toList());
        return ResponseEntity.ok(ApiResponse.success(users, "Users fetched successfully"));
    }

    /** Get only currently logged-in (online) users */
    @GetMapping("/online")
    public ResponseEntity<ApiResponse<List<UserSummaryDTO>>> getOnlineUsers() {
        List<UserSummaryDTO> online = userRepository.findAll().stream()
                .filter(User::isOnline)
                .map(this::toDTO)
                .collect(Collectors.toList());
        return ResponseEntity.ok(ApiResponse.success(online, "Online users fetched"));
    }

    /** Admin sends a custom email to a specific user */
    @PostMapping("/{userId}/send-email")
    public ResponseEntity<ApiResponse<String>> sendEmailToUser(
            @PathVariable Long userId,
            @Valid @RequestBody AdminEmailRequest request) {

        log.info("Admin sending email to userId={} | Subject: {}", userId, request.getSubject());

        User user = userRepository.findById(userId)
                .orElseThrow(() -> new ResourceNotFoundException("User not found with id: " + userId));

        try {
            emailService.sendAdminMessageToUser(
                    user.getEmail(),
                    user.getName(),
                    request.getSubject(),
                    request.getMessage()
            );

            log.info("✅ Email sent to {}", user.getEmail());
            return ResponseEntity.ok(ApiResponse.success(
                    "Email sent to " + user.getEmail(),
                    "Email sent successfully to " + user.getName()
            ));

        } catch (Exception e) {
            log.error("❌ Failed to send email to {}: {}", user.getEmail(), e.getMessage());
            return ResponseEntity
                    .status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(ApiResponse.error("Failed to send email: " + e.getMessage()));
        }
    }

    /** Mark user offline (called on logout) */
    @PostMapping("/{userId}/logout")
    public ResponseEntity<ApiResponse<String>> markOffline(@PathVariable Long userId) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));
        user.setOnline(false);
        userRepository.save(user);
        return ResponseEntity.ok(ApiResponse.success("User marked offline", "OK"));
    }

    private UserSummaryDTO toDTO(User u) {
        return UserSummaryDTO.builder()
                .id(u.getId())
                .name(u.getName())
                .email(u.getEmail())
                .role(u.getRole().name())
                .createdAt(u.getCreatedAt())
                .lastLoginAt(u.getLastLoginAt())
                .online(u.isOnline())
                .build();
    }
}
