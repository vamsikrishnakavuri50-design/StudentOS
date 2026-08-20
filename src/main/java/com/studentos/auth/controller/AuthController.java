package com.studentos.auth.controller;

import org.springframework.web.bind.annotation.*;

import com.studentos.auth.dto.LoginRequest;
import com.studentos.auth.dto.LoginResponse;
import com.studentos.auth.service.AuthService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthService authService;

    @PostMapping("/login")
    public LoginResponse login(
            @RequestBody
            LoginRequest request) {

        return authService.login(
                request);
    }
}