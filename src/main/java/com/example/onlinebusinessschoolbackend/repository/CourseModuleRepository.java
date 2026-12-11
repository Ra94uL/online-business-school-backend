package com.example.onlinebusinessschoolbackend.repository;

import com.example.onlinebusinessschoolbackend.model.CourseModule;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface CourseModuleRepository extends JpaRepository<CourseModule,Integer> {

    @Query("""
            SELECT module FROM CourseModule module
            WHERE module.course.course_id = :courseId
            ORDER BY module.sequence_number ASC
            """)
    List<CourseModule> findModulesByCourseId(@Param("courseId") int courseId);
}
