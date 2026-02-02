package com.springhello.hi.repository;

import com.springhello.hi.entity.Department;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface DepartmentRepository extends JpaRepository<Department, Long> {

    Optional<Department> findByName(String name);
    boolean existsByName(String name);

    @Query("SELECT COUNT(u) FROM User u WHERE u.department.id = :departmentId")
    Long countUsersInDepartment(@Param("departmentId") Long departmentId);

    @Query("SELECT d FROM Department d WHERE LOWER(d.name) LIKE LOWER(CONCAT('%', :keyword, '%'))")
    java.util.List<Department> searchByName(@Param("keyword") String keyword);
}