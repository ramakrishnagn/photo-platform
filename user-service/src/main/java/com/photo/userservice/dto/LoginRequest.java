package com.photo.userservice.dto;

public record LoginRequest(
        String email,
        String password
) {}