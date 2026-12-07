package com.example.onlinebusinessschoolbackend.CourseService;

import com.example.onlinebusinessschoolbackend.exception.CourseNotFoundException;
import com.example.onlinebusinessschoolbackend.model.Course;
import com.example.onlinebusinessschoolbackend.service.CourseService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;


@SpringBootTest
public class CourseServiceIntegrationTest {

   @Autowired
   private CourseService courseService;

   @Test
   public void getCourse(){

      Course course = courseService.getCourseById(1);

      String title = course.getTitle();

      assertEquals ("business management",title);
   }

   @Test
   public void courseIsMissing(){

      assertThrows(CourseNotFoundException.class,()-> courseService.getCourseById(2));

   }





}
