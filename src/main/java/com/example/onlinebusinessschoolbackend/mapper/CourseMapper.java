package com.example.onlinebusinessschoolbackend.mapper;

import com.example.onlinebusinessschoolbackend.dto.CourseResponseDto;
import com.example.onlinebusinessschoolbackend.model.Course;

public final class CourseMapper {
    private CourseMapper(){}

    public static CourseResponseDto toDto(Course course){
        if(course == null){
            return null;
        }
        return new CourseResponseDto(
                course.getCourse_id(),
                course.getCourse_code(),
                course.getTitle(),
                course.getDescription(),
                course.getDuration(),
                course.getDuration_unit(),
                course.getPrice(),
                course.getImage_url()
        );
    }
}