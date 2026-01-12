package com.joseangel.user_service.dto.auth;

public record AuthResponse(
        String email,
        String token
) {}