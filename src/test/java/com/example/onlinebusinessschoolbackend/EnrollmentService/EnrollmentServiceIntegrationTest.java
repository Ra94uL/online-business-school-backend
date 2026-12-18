package com.example.onlinebusinessschoolbackend.EnrollmentService;


import com.example.onlinebusinessschoolbackend.repository.EnrollmentRepository;
import com.example.onlinebusinessschoolbackend.service.EnrollmentService;
import jakarta.transaction.Transactional;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.jdbc.Sql;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

@SpringBootTest
public class EnrollmentServiceIntegrationTest {

    @Autowired
    private EnrollmentService enrollmentService;

    @Test
    @Sql(("/sql/test-database-data.sql"))
    @Transactional
    public void countConfirmedEnrollmentsByStudentAndCourse(){

       boolean count = enrollmentService.hasCourseAccess(100,100);

        assertTrue(count);
    }


    @Test
    @Sql(("/sql/test-database-data.sql"))
    @Transactional
    public void countPENDINGEnrollmentsByStudentAndCourse(){
        boolean count = enrollmentService.hasCourseAccess(101,101);


        assertFalse(count);
    }





}
