package com.joseangel.user_service.security;

import com.joseangel.user_service.dto.auth.AuthResponse;
import com.joseangel.user_service.dto.auth.LoginRequest;
import com.joseangel.user_service.dto.auth.RegisterRequest;

public interface AuthService {

    AuthResponse register(RegisterRequest request);

    AuthResponse login(LoginRequest request);
}