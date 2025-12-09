package com.taskit.service;

import com.taskit.dto.request.LoginRequest;
import com.taskit.dto.request.RegisterRequest;
import com.taskit.dto.response.LoginResponse;
import com.taskit.dto.response.UserResponse;
import com.taskit.entity.User;
import com.taskit.entity.UserSettings;
import com.taskit.exception.BadRequestException;
import com.taskit.exception.UnauthorizedException;
import com.taskit.repository.UserRepository;
import com.taskit.repository.UserSettingsRepository;
import com.taskit.util.JwtUtil;
import org.springframework.security.crypto.password.PasswordEncoder;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final UserRepository userRepository;
    private final UserSettingsRepository userSettingsRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtUtil jwtUtil;

    @Transactional
    public UserResponse register(RegisterRequest request) {
        if (userRepository.existsByUsername(request.getUsername())) {
            throw new BadRequestException("Username already exists");
        }

        if (userRepository.existsByEmail(request.getEmail())) {
            throw new BadRequestException("Email already exists");
        }

        User user = new User(
                request.getUsername(),
                request.getEmail(),
                passwordEncoder.encode(request.getPassword()),
                request.getRole());

        User savedUser = userRepository.save(user);

        // Create default user settings
        UserSettings settings = new UserSettings(savedUser.getId());
        userSettingsRepository.save(settings);

        return mapToResponse(savedUser);
    }

    public LoginResponse login(LoginRequest request) {
        User user = userRepository.findByUsername(request.getUsernameOrEmail())
                .orElseGet(() -> userRepository.findByEmail(request.getUsernameOrEmail())
                        .orElseThrow(() -> new UnauthorizedException("Invalid credentials")));

        if (!passwordEncoder.matches(request.getPassword(), user.getPassword())) {
            throw new UnauthorizedException("Invalid credentials");
        }

        String token = jwtUtil.generateToken(user.getUsername(), user.getId(), user.getRole().name());
        String refreshToken = jwtUtil.generateToken(user.getUsername(), user.getId(), user.getRole().name());

        return new LoginResponse(token, refreshToken, "Bearer", mapToResponse(user));
    }

    private UserResponse mapToResponse(User user) {
        return UserResponse.builder()
                .id(user.getId())
                .username(user.getUsername())
                .email(user.getEmail())
                .role(user.getRole())
                .profilePicture(user.getProfilePicture())
                .bio(user.getBio())
                .timezone(user.getTimezone())
                .language(user.getLanguage())
                .emailVerified(user.getEmailVerified())
                .createdAt(user.getCreatedAt())
                .updatedAt(user.getUpdatedAt())
                .build();
    }
}
