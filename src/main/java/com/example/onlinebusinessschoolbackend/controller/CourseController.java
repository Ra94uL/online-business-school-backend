package com.example.onlinebusinessschoolbackend.controller;
import com.example.onlinebusinessschoolbackend.dto.CourseResponseDto;
import com.example.onlinebusinessschoolbackend.mapper.CourseMapper;
import com.example.onlinebusinessschoolbackend.model.Course;
import com.example.onlinebusinessschoolbackend.service.CourseService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/courses")
public class CourseController {
    private final CourseService courseService;
    public CourseController(CourseService courseService){
        this.courseService=courseService;
    }
    @GetMapping("/{id}")
    public ResponseEntity<CourseResponseDto>getCourseById(@PathVariable int id){
        Course course=courseService.getCourseById(id);
        return ResponseEntity.ok(CourseMapper.toDto(course));
    }
}