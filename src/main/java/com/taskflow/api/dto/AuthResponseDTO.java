package com.taskflow.api.dto;

public record AuthResponseDTO(
        String token,
        String tokenType
) {
    public AuthResponseDTO(String token) {
        this(token, "Bearer");
    }
}