package com.example.onlinebusinessschoolbackend.service;

import com.example.onlinebusinessschoolbackend.exception.CourseNotFoundException;
import com.example.onlinebusinessschoolbackend.model.Course;
import com.example.onlinebusinessschoolbackend.repository.CourseRepository;
import org.springframework.data.crossstore.ChangeSetPersister;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CourseService {

    private final CourseRepository courseRepository;


    public CourseService(CourseRepository courseRepository) {
        this.courseRepository = courseRepository;
    }


    public Course getCourseById(int id){

        Course course = courseRepository.findById(id)
                .orElseThrow(() -> new CourseNotFoundException("the course was not found"));


        return course;

    }

    public List<Course> getAllCourses(){
        return courseRepository.findAll();
    }

}
