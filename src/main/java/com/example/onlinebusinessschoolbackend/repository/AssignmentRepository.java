package com.example.onlinebusinessschoolbackend.repository;

import com.example.onlinebusinessschoolbackend.model.Assignment;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface AssignmentRepository extends JpaRepository<Assignment, Integer> {

    @Query("""
            SELECT a FROM Assignment a
            WHERE a.courseModule.module_id = :moduleId
            """)
    List<Assignment> findAssignmentsByModuleId(@Param("moduleId") int moduleId);
}
