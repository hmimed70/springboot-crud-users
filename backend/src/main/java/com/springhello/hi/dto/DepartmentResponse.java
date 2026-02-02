package com.springhello.hi.dto;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record DepartmentResponse(
        @JsonProperty("id") Long id,
        @JsonProperty("name") String name,
        @JsonProperty("description") String description,
        @JsonProperty("userCount") Integer userCount,
        @JsonProperty("managerId") Long managerId,
        @JsonProperty("managerName") String managerName,
        @JsonProperty("createdAt") String createdAt,
        @JsonProperty("updatedAt") String updatedAt
) {
    // Factory method that accepts department and userCount
    public static DepartmentResponse fromEntity(com.springhello.hi.entity.Department department,
                                                Integer userCount) {
        if (department == null) {
            return null;
        }

        return new DepartmentResponse(
                department.getId(),
                department.getName(),
                department.getDescription(),
                userCount,
                department.getManager() != null ? department.getManager().getId() : null,
                department.getManager() != null ? department.getManager().getName() : null,
                department.getCreatedAt() != null ? department.getCreatedAt().toString() : null,
                department.getUpdatedAt() != null ? department.getUpdatedAt().toString() : null
        );
    }

    // Overloaded method without userCount
    public static DepartmentResponse fromEntity(com.springhello.hi.entity.Department department) {
        return fromEntity(department, null);
    }
}