package com.learning.projects.lovable_clone.dto.auth;

public record LoginRequest(
        String email,
        String password
) {
}
