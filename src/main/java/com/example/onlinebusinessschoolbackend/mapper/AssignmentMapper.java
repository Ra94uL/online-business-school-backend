package com.example.onlinebusinessschoolbackend.mapper;

import com.example.onlinebusinessschoolbackend.dto.AssignmentResponseDto;
import com.example.onlinebusinessschoolbackend.dto.CourseResponseDto;
import com.example.onlinebusinessschoolbackend.model.Assignment;
import com.example.onlinebusinessschoolbackend.model.Course;

public final class AssignmentMapper {
    private AssignmentMapper(){
    }

    public static AssignmentResponseDto toDto(Assignment assignment){
        if(assignment==null){
            return null;
        }
        return new AssignmentResponseDto(
                assignment.getAssignment_id(),
                assignment.getTitle(),
                assignment.getDescription(),
                assignment.getDue_date());
    }
}
