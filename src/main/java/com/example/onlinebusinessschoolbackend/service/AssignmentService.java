package com.example.onlinebusinessschoolbackend.service;

import com.example.onlinebusinessschoolbackend.model.Assignment;
import com.example.onlinebusinessschoolbackend.repository.AssignmentRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AssignmentService {

    private final AssignmentRepository assignmentRepository;

    public AssignmentService(AssignmentRepository assignmentRepository) {
        this.assignmentRepository = assignmentRepository;
    }

    public List<Assignment> getAssignmentsByModuleId(int moduleId) {
        return assignmentRepository.findAssignmentsByModuleId(moduleId);
    }
}
