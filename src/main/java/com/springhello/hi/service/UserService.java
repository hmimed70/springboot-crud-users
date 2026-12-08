package com.springhello.hi.service;

import com.springhello.hi.dto.UserRequest;
import com.springhello.hi.dto.UserResponse;
import com.springhello.hi.entity.Department;
import com.springhello.hi.entity.User;
import com.springhello.hi.exception.UserNotFoundException;
import com.springhello.hi.repository.DepartmentRepository;
import com.springhello.hi.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.StringUtils;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
@Transactional
@Slf4j
public class UserService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final DepartmentRepository departmentRepository;

    // CRUD methods
    @Transactional(readOnly = true)
    public List<UserResponse> getAllUsers() {
        log.debug("Fetching all users");
        return userRepository.findAll().stream()
                .map(this::mapToResponse)
                .toList();
    }

    @Transactional(readOnly = true)
    public UserResponse getUserById(Long id) {
        log.debug("Fetching user with id: {}", id);
        User user = userRepository.findById(id)
                .orElseThrow(() -> new UserNotFoundException("User with id " + id + " not found"));
        return mapToResponse(user);
    }

    @Transactional
    public UserResponse createUser(UserRequest request) {
        log.debug("Creating user with email: {}", request.email());

        validateEmailNotExists(request.email());

        User user = mapToEntity(request);
        user.setPassword(passwordEncoder.encode(request.password()));

        User savedUser = userRepository.save(user);
        return mapToResponse(savedUser);
    }

    @Transactional
    public UserResponse updateUser(Long id, UserRequest request) {
        log.debug("Updating user with id: {}", id);

        User user = userRepository.findById(id)
                .orElseThrow(() -> new UserNotFoundException("User with id " + id + " not found"));

        // Update department only if it changed
        if (request.departmentId() > 0) {
            Department newDepartment = departmentRepository.findById(request.departmentId())
                    .orElseThrow(() -> new RuntimeException("Department not found"));

            if (user.getDepartment() == null || !user.getDepartment().getId().equals(newDepartment.getId())) {
                user.setDepartment(newDepartment);
            }
        } else {
            // Optional: remove department if request.departmentId() is 0
            user.setDepartment(null);
        }

        // Validate email if changed
        if (!user.getEmail().equals(request.email())) {
            validateEmailNotExists(request.email());
            user.setEmail(request.email());
        }

        // Update other fields
        user.setName(request.name());
        user.setRole(request.role());

        // Update password only if provided
        if (StringUtils.hasText(request.password())) {
            user.setPassword(passwordEncoder.encode(request.password()));
        }

        User updatedUser = userRepository.save(user);
        return mapToResponse(updatedUser);
    }

    @Transactional
    public void deleteUser(Long id) {
        log.debug("Deleting user with id: {}", id);

        if (!userRepository.existsById(id)) {
            throw new UserNotFoundException("User with id " + id + " not found");
        }

        userRepository.deleteById(id);
    }

    // Authentication helper methods
    @Transactional(readOnly = true)
    public Optional<User> findByEmail(String email) {
        log.debug("Finding user by email: {}", email);
        return userRepository.findByEmail(email);
    }

    @Transactional
    public UserResponse registerUser(UserRequest request) {
        log.debug("Registering user with email: {}", request.email());

        // For registration, we can add additional validations if needed
        validateEmailNotExists(request.email());

        User user = mapToEntity(request);
        user.setPassword(passwordEncoder.encode(request.password()));

        User savedUser = userRepository.save(user);
        return mapToResponse(savedUser);
    }

    @Transactional(readOnly = true)
    public boolean isOwner(Authentication authentication, Long id) {
        String username = authentication.getName();
        User user = userRepository.findByEmail(username)
                .orElseThrow(() -> new UserNotFoundException("User not found with email: " + username));
        return user.getId().equals(id);
    }

    // Helper methods
    private void validateEmailNotExists(String email) {
        if (userRepository.existsByEmail(email)) {
            throw new IllegalArgumentException("Email already exists: " + email);
        }
    }

    private User mapToEntity(UserRequest request) {
        Department department = null;

// Only fetch if departmentId is provided
        if (request.departmentId() > 0) {
            department = departmentRepository.findById((long) request.departmentId())
                    .orElseThrow(() -> new RuntimeException("Department not found"));
        }

// Then build User
        User user = User.builder()
                .name(request.name())
                .email(request.email())
                .password(request.password()) // encode before saving
                .role(request.role())
                .department(department)   // pass entity, not int
                .build();
        return user;
    }

    private UserResponse mapToResponse(User user) {
        return new UserResponse(
                user.getId(),
                user.getName(),
                user.getEmail(),
                user.getRole(),
               user.getDepartement()
        );
    }
}