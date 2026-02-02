package com.springhello.hi.dto;
import com.springhello.hi.entity.Role;
import jakarta.validation.constraints.NotBlank;

public record LoginResponse(
        @NotBlank(message = "Token is required")
        String Token,

        @NotBlank(message = "Role is required")
        Role role
) {}
