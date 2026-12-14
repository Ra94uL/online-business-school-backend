package com.example.onlinebusinessschoolbackend.assignmentService;

import com.example.onlinebusinessschoolbackend.model.Assignment;
import com.example.onlinebusinessschoolbackend.service.AssignmentService;
import jakarta.transaction.Transactional;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.jdbc.Sql;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

@SpringBootTest
public class AssignmentServiceIntegrationTest {

    @Autowired
    private AssignmentService assignmentService;

    @Test
    @Sql("/sql/test-assignment-data.sql")
    @Transactional
    public void assignmentsIncludeNoDueDateAndExcludeOtherModules() {
        List<Assignment> assignments = assignmentService.getAssignmentsByModuleId(100);

        assertEquals(List.of(100, 101), assignments.stream()
                .map(Assignment::getAssignment_id)
                .sorted()
                .toList());
        assertNull(assignments.stream()
                .filter(assignment -> assignment.getAssignment_id() == 100)
                .findFirst()
                .orElseThrow()
                .getDue_date());
        assertTrue(assignments.stream().allMatch(
                assignment -> assignment.getCourseModule().getModule_id() == 100
        ));
    }

    @Test
    @Sql("/sql/test-assignment-data.sql")
    @Transactional
    public void moduleWithoutAssignmentsReturnsEmptyList() {
        List<Assignment> assignments = assignmentService.getAssignmentsByModuleId(102);

        assertTrue(assignments.isEmpty());
    }
}
