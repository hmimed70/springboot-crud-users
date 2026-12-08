package com.springhello.hi.dto;

import com.springhello.hi.entity.Role;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record UserRequest(

        @NotBlank(message = "Name is required", groups = {CreateValidation.class, UpdateValidation.class})
        @Size(min = 2, max = 100, message = "Name must be between 2 and 100 characters")
        String name,

        @NotBlank(message = "Email is required", groups = {CreateValidation.class, UpdateValidation.class})
        @Email(message = "Email should be valid")
        String email,

        @NotBlank(message = "Password is required", groups = {CreateValidation.class, RegisterValidation.class})
        @Size(min = 6, message = "Password must be at least 6 characters")
        String password,

        @NotNull(message = "Role is required", groups = {CreateValidation.class, UpdateValidation.class})
        Role role,

        Long departmentId // Optional
) {

    // Validation groups
    public interface CreateValidation {}
    public interface UpdateValidation {}
    public interface RegisterValidation {}
}
