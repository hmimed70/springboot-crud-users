package com.springhello.hi.dto;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.springhello.hi.entity.Department;
import com.springhello.hi.entity.Role;

@JsonInclude(JsonInclude.Include.NON_NULL) // Only include non-null fields in JSON
public record UserResponse(
        Long id,
        String name,
        String email,
        Role role,
        Department department
) {}