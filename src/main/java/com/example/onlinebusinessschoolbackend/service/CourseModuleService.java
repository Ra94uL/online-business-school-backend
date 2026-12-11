package com.example.onlinebusinessschoolbackend.service;

import com.example.onlinebusinessschoolbackend.model.CourseModule;
import com.example.onlinebusinessschoolbackend.repository.CourseModuleRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CourseModuleService {

    private final CourseModuleRepository courseModuleRepository;


    public CourseModuleService(CourseModuleRepository courseModuleRepository) {
        this.courseModuleRepository = courseModuleRepository;
    }

    public List<CourseModule> findModulesByCourseId(int courseId){
        return courseModuleRepository.findModulesByCourseId(courseId);
    }


}
