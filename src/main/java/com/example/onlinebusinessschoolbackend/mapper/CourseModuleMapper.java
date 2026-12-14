package com.example.onlinebusinessschoolbackend.mapper;

import com.example.onlinebusinessschoolbackend.dto.CourseModuleResponseDto;
import com.example.onlinebusinessschoolbackend.model.CourseModule;

public final class CourseModuleMapper {
    private CourseModuleMapper(){}

    public static CourseModuleResponseDto toDto(CourseModule module){
        if(module==null){
            return null;
        }
        return new CourseModuleResponseDto(
                module.getModule_id(),
                module.getTitle(),
                module.getDescription(),
                module.getSequence_number()
        );
    }
}
