package com.example.onlinebusinessschoolbackend.repository;

import com.example.onlinebusinessschoolbackend.model.Enrollment;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface EnrollmentRepository extends JpaRepository<Enrollment,Integer> {


    @Query("""
           SELECT COUNT ( enrollment) FROM Enrollment enrollment
           WHERE enrollment.student.student_id = :studentId
           AND
           enrollment.course.course_id = :course_id
           AND 
           enrollment.status = 'Confirmed'
           """)
    public Long countConfirmedEnrollmentsByStudentAndCourse
            (@Param("studentId")int studentId,
             @Param("course_id")int courseId);
}
