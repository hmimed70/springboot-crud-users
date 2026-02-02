package com.springhello.hi.service;

import com.springhello.hi.dto.DepartmentRequest;
import com.springhello.hi.dto.DepartmentResponse;
import com.springhello.hi.entity.Department;
import com.springhello.hi.entity.User;
import com.springhello.hi.exception.NotFoundExeption;
import com.springhello.hi.exception.DuplicateResourceException;
import com.springhello.hi.repository.DepartmentRepository;
import com.springhello.hi.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
@Slf4j
public class DepartmentService {

    private final DepartmentRepository departmentRepository;
    private static final DateTimeFormatter FORMATTER = DateTimeFormatter.ISO_LOCAL_DATE_TIME;
    private final UserRepository userRepository;
    @Transactional(readOnly = true)
    public List<DepartmentResponse> getAllDepartments() {
        log.debug("Fetching all departments");
        return departmentRepository.findAll().stream()
                .map(this::mapToResponse)
                .toList();
    }

    @Transactional(readOnly = true)
    public DepartmentResponse getDepartmentById(Long id) {
        log.debug("Fetching department with id: {}", id);
        Department department = findDepartmentById(id);
        return mapToResponse(department);
    }

    @Transactional(readOnly = true)
    public List<DepartmentResponse> searchDepartments(String keyword) {
        log.debug("Searching departments with keyword: {}", keyword);
        return departmentRepository.searchByName(keyword).stream()
                .map(this::mapToResponse)
                .toList();
    }

    @Transactional
    public DepartmentResponse createDepartment(DepartmentRequest request) throws DuplicateResourceException {
        log.debug("Creating department with name: {}", request.name());

        validateDepartmentNameNotExists(request.name());
        User manager = null;
        if (request.managerId() != null) {
            manager = userRepository.findById(request.managerId())
                    .orElseThrow(() -> new RuntimeException("Manager not found"));
        }

        Department department = Department.builder()
                .name(request.name())
                .description(request.description())
                .manager(manager)
                .build();

        Department savedDepartment = departmentRepository.save(department);
        log.info("Department created with id: {}", savedDepartment.getId());

        return mapToResponse(savedDepartment);
    }

    @Transactional
    public DepartmentResponse updateDepartment(Long id, DepartmentRequest request) throws DuplicateResourceException {
        log.debug("Updating department with id: {}", id);

        Department department = findDepartmentById(id);

        // Check if name is being changed and if new name already exists
        if (!department.getName().equals(request.name())
                && departmentRepository.existsByName(request.name())) {
            throw new DuplicateResourceException("Department with name '" + request.name() + "' already exists");
        }

        department.setName(request.name());

        Department updatedDepartment = departmentRepository.save(department);
        log.info("Department updated with id: {}", id);

        return mapToResponse(updatedDepartment);
    }

    @Transactional
    public void deleteDepartment(Long id) {
        log.debug("Deleting department with id: {}", id);

        Department department = findDepartmentById(id);

        // Check if department has users before deleting
        Long userCount = departmentRepository.countUsersInDepartment(id);
        if (userCount > 0) {
            throw new IllegalStateException(
                    String.format("Cannot delete department with id %d. It has %d users assigned.", id, userCount)
            );
        }

        departmentRepository.delete(department);
        log.info("Department deleted with id: {}", id);
    }

    @Transactional
    public DepartmentResponse assignManager(Long departmentId, Long managerId) {
        log.debug("Assigning manager {} to department {}", managerId, departmentId);

        Department department = findDepartmentById(departmentId);
        // You would need a UserService to fetch and validate the manager
        // For now, this is a placeholder for the logic
        // department.setManagerId(managerId);

        Department updatedDepartment = departmentRepository.save(department);
        return mapToResponse(updatedDepartment);
    }

    @Transactional(readOnly = true)
    public Long countUsersInDepartment(Long departmentId) {
        return departmentRepository.countUsersInDepartment(departmentId);
    }

    // Helper methods
    private Department findDepartmentById(Long id) {
        return departmentRepository.findById(id)
                .orElseThrow(() -> new NotFoundExeption(
                        "Department with id " + id + " not found"));
    }

    private void validateDepartmentNameNotExists(String name) throws DuplicateResourceException {
        if (departmentRepository.existsByName(name)) {
            throw new DuplicateResourceException("Department with name '" + name + "' already exists");
        }
    }

    private DepartmentResponse mapToResponse(Department department) {
        Long userCount = departmentRepository.countUsersInDepartment(department.getId());

        return DepartmentResponse.fromEntity(department, userCount != null ? userCount.intValue() : 0);
    }

    private String formatDateTime(LocalDateTime dateTime) {
        return dateTime != null ? dateTime.format(FORMATTER) : null;
    }
}