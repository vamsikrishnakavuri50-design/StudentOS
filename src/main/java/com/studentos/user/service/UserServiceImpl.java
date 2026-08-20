package com.studentos.user.service;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.studentos.user.dto.UserProfileResponse;
import com.studentos.user.dto.UserRegistrationRequest;
import com.studentos.user.dto.UserResponse;
import com.studentos.user.entity.User;
import com.studentos.user.repository.UserRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class UserServiceImpl
        implements UserService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    @Override
    public UserResponse registerUser(
            UserRegistrationRequest request) {

        if (userRepository.existsByEmail(
                request.getEmail())) {

            throw new RuntimeException(
                    "Email already exists");
        }

        User user = User.builder()
                .fullName(request.getFullName())
                .email(request.getEmail())
                .password(
                        passwordEncoder.encode(
                                request.getPassword()))
                .educationType(
                        request.getEducationType())
                .degreeName(
                        request.getDegreeName())
                .year(request.getYear())
                .semester(
                        request.getSemester())
                .dreamRole(
                        request.getDreamRole())
                .role("STUDENT")
                .enabled(true)
                .build();

        User savedUser =
                userRepository.save(user);

        return UserResponse.builder()
                .id(savedUser.getId())
                .fullName(
                        savedUser.getFullName())
                .email(
                        savedUser.getEmail())
                .educationType(
                        savedUser.getEducationType())
                .degreeName(
                        savedUser.getDegreeName())
                .build();
    }
    @Override
    public UserProfileResponse getProfile(
            String email) {

        User user =
                userRepository.findByEmail(email)
                .orElseThrow(() ->
                        new RuntimeException(
                                "User not found"));

        return UserProfileResponse.builder()
                .id(user.getId())
                .fullName(user.getFullName())
                .email(user.getEmail())
                .educationType(
                        user.getEducationType())
                .degreeName(
                        user.getDegreeName())
                .year(user.getYear())
                .semester(
                        user.getSemester())
                .dreamRole(
                        user.getDreamRole())
                .role(user.getRole())
                .enabled(user.getEnabled())
                .createdAt(user.getCreatedAt())
                .updatedAt(user.getUpdatedAt())
                .build();
    }
}