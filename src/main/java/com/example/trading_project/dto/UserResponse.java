package com.example.trading_project.dto;

public record UserResponse(
        Long id,
        String firstName,
        String lastName,
        String email
) {
}
