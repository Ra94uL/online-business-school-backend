package com.example.onlinebusinessschoolbackend.repository;

import com.example.onlinebusinessschoolbackend.model.Lecture;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface LectureRepository extends JpaRepository<Lecture, Integer> {

    @Query("""
            SELECT l FROM Lecture l
            WHERE l.courseModule.module_id = :moduleId
            ORDER BY l.lecture_sequence_number ASC
            """)
    List<Lecture> findLecturesByModuleId(@Param("moduleId") int moduleId);

    @Query("""
            SELECT l FROM Lecture l
            WHERE l.courseModule.course.course_id = :courseId
            ORDER BY l.courseModule.sequence_number ASC,
                     l.lecture_sequence_number ASC
            """)
    List<Lecture> findLecturesByCourseId(@Param("courseId") int courseId);
}