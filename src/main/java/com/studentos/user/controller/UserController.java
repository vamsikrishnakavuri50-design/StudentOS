package com.studentos.user.controller;

import org.springframework.web.bind.annotation.GetMapping;
import io.swagger.v3.oas.annotations.security.
SecurityRequirement;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.studentos.user.dto.UserRegistrationRequest;
import com.studentos.user.dto.UserResponse;
import com.studentos.user.service.UserService;

import lombok.RequiredArgsConstructor;

import jakarta.validation.Valid;
import java.security.Principal;
import com.studentos.user.dto.UserProfileResponse;
import io.swagger.v3.oas.annotations.tags.Tag;

@Tag(
        name = "User APIs",
        description = "StudentOS User Management APIs"
)
@RestController
@RequestMapping("/api/users")
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;

    @PostMapping("/register")
    public UserResponse registerUser(
    		@Valid 
            @RequestBody
            UserRegistrationRequest request) {

        return userService
                .registerUser(request);
    }
    
    @GetMapping("/profile")
    @SecurityRequirement(name = "bearerAuth")
    public UserProfileResponse profile(
            Principal principal) {

        return userService.getProfile(
                principal.getName());
    }
    
    @PostMapping("/logout")
    public String logout(){

        return "Logout Successful";
    }
    
    
}