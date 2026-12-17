package com.example.onlinebusinessschoolbackend.courseService;

import com.example.onlinebusinessschoolbackend.exception.CourseNotFoundException;
import com.example.onlinebusinessschoolbackend.model.Course;
import com.example.onlinebusinessschoolbackend.service.CourseService;
import jakarta.transaction.Transactional;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.jdbc.Sql;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;


@SpringBootTest
public class CourseServiceIntegrationTest {

   @Autowired
   private CourseService courseService;

   @Test
   @Sql("/sql/test-database-data.sql")
   @Transactional
   public void getCourse(){

      Course course = courseService.getCourseById(2);

      String title = course.getTitle();

      assertEquals ("business management",title);
   }

   @Test
   public void courseIsMissing(){

      assertThrows(CourseNotFoundException.class,()-> courseService.getCourseById(-1));

   }





}
