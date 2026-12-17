package com.example.onlinebusinessschoolbackend.mapper;

import com.example.onlinebusinessschoolbackend.dto.StudentResponseDto;
import com.example.onlinebusinessschoolbackend.model.Student;

public final class StudentMapper {

    private StudentMapper() {}

    public static StudentResponseDto toDto(Student student) {
        if (student == null) {
            return null;
        }

        return new StudentResponseDto(
                student.getStudent_id(),
                student.getName(),
                student.getDate_of_birth(),
                student.getPhone_number(),
                student.getCountry()
        );
    }
}