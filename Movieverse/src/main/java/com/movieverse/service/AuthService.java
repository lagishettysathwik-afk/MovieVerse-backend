package com.movieverse.service;

import com.movieverse.dto.request.LoginRequest;
import com.movieverse.dto.request.RegisterRequest;
import com.movieverse.dto.response.AuthResponse;

public interface AuthService {
    AuthResponse register(RegisterRequest request);
    AuthResponse login(LoginRequest request);
}
