package com.example.onlinebusinessschoolbackend.repository;

import com.example.onlinebusinessschoolbackend.entity.Course;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CourseRepository extends JpaRepository<Course, Integer> {
}
