package com.example.onlinebusinessschoolbackend.service;

import com.example.onlinebusinessschoolbackend.repository.EnrollmentRepository;
import org.springframework.stereotype.Service;

@Service
public class EnrollmentService {

    private final EnrollmentRepository enrollmentRepository;


    public EnrollmentService(EnrollmentRepository enrollmentRepository) {
        this.enrollmentRepository = enrollmentRepository;
    }

    public boolean hasCourseAccess(int studentId, int courseId){
        Long count = enrollmentRepository.countConfirmedEnrollmentsByStudentAndCourse(studentId,courseId);

        return count > 0;
    }




}
