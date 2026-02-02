package com.springhello.hi.controller;

import com.springhello.hi.dto.DepartmentRequest;
import com.springhello.hi.dto.DepartmentResponse;
import com.springhello.hi.exception.DuplicateResourceException;
import com.springhello.hi.service.DepartmentService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/departments")
@RequiredArgsConstructor
@Tag(name = "Departments", description = "Department management APIs")
public class DepartmentController {

    private final DepartmentService departmentService;

    @GetMapping
    @Operation(summary = "Get all departments")
    public ResponseEntity<List<DepartmentResponse>> getAllDepartments() {
        return ResponseEntity.ok(departmentService.getAllDepartments());
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get department by ID")
    public ResponseEntity<DepartmentResponse> getDepartmentById(@PathVariable Long id) {
        return ResponseEntity.ok(departmentService.getDepartmentById(id));
    }

    @GetMapping("/search")
    @Operation(summary = "Search departments by name")
    public ResponseEntity<List<DepartmentResponse>> searchDepartments(
            @RequestParam String keyword) {
        return ResponseEntity.ok(departmentService.searchDepartments(keyword));
    }

    @PostMapping
    @PreAuthorize("hasRole('ADMIN')")
    @Operation(summary = "Create new department")
    public ResponseEntity<DepartmentResponse> createDepartment(
            @Valid @RequestBody DepartmentRequest request) throws DuplicateResourceException {
        DepartmentResponse response = departmentService.createDepartment(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    @Operation(summary = "Update department")
    public ResponseEntity<DepartmentResponse> updateDepartment(
            @PathVariable Long id,
            @Valid @RequestBody DepartmentRequest request) throws DuplicateResourceException {
        return ResponseEntity.ok(departmentService.updateDepartment(id, request));
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    @Operation(summary = "Delete department")
    public ResponseEntity<Void> deleteDepartment(@PathVariable Long id) {
        departmentService.deleteDepartment(id);
        return ResponseEntity.noContent().build();
    }

    @PatchMapping("/{departmentId}/manager/{managerId}")
    @PreAuthorize("hasRole('ADMIN')")
    @Operation(summary = "Assign manager to department")
    public ResponseEntity<DepartmentResponse> assignManager(
            @PathVariable Long departmentId,
            @PathVariable Long managerId) {
        return ResponseEntity.ok(departmentService.assignManager(departmentId, managerId));
    }

    @GetMapping("/{id}/user-count")
    @Operation(summary = "Get user count in department")
    public ResponseEntity<Long> getUserCount(@PathVariable Long id) {
        Long userCount = departmentService.countUsersInDepartment(id);
        return ResponseEntity.ok(userCount);
    }
}