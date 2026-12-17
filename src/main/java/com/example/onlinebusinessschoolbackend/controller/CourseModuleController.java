package com.example.onlinebusinessschoolbackend.controller;

import com.example.onlinebusinessschoolbackend.dto.CourseModuleResponseDto;
import com.example.onlinebusinessschoolbackend.mapper.CourseModuleMapper;
import com.example.onlinebusinessschoolbackend.service.CourseModuleService;
import com.example.onlinebusinessschoolbackend.service.CourseService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/courses/{courseId}/modules")
public class CourseModuleController {

    private final CourseModuleService courseModuleService;
    private final CourseService courseService;

    public CourseModuleController(CourseModuleService courseModuleService, CourseService courseService) {
        this.courseModuleService = courseModuleService;
        this.courseService = courseService;
    }

    @GetMapping
    public ResponseEntity<List<CourseModuleResponseDto>> getModulesByCourseId(@PathVariable int courseId) {
        courseService.getCourseById(courseId);
        List<CourseModuleResponseDto> modules = courseModuleService.findModulesByCourseId(courseId)
                .stream()
                .map(CourseModuleMapper::toDto)
                .toList();
        return ResponseEntity.ok(modules);
    }
}
