package com.springhello.hi.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record DepartmentRequest(
        @NotBlank(message = "Department name is required")
        @Size(min = 2, max = 100, message = "Department name must be between 2 and 100 characters")
        String name,

        String description,  // Optional field

        Long managerId       // Optional manager user ID
) {
        // Compact constructor to avoid null description
        public DepartmentRequest {
                description = description != null ? description : "";
        }

        // Factory method for convenience
        public static DepartmentRequest withName(String name) {
                return new DepartmentRequest(name, null, null);
        }
}
