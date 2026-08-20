package com.studentos.user.service;

import com.studentos.user.dto.UserProfileResponse;
import com.studentos.user.dto.UserRegistrationRequest;
import com.studentos.user.dto.UserResponse;

public interface UserService {

    UserResponse registerUser(
            UserRegistrationRequest request);

    UserProfileResponse getProfile(
            String email);
}