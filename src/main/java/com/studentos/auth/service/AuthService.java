package com.studentos.auth.service;

import com.studentos.auth.dto.LoginRequest;
import com.studentos.auth.dto.LoginResponse;

public interface AuthService {

    LoginResponse login(
            LoginRequest request);

}