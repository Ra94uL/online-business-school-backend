package com.example.onlinebusinessschoolbackend.controller;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.test.context.jdbc.Sql;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.transaction.annotation.Transactional;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
@Transactional

public class CourseControllerIntegrationTest {
    @Autowired
    private MockMvc mockMvc;

    @Test
    @Sql("/sql/test-course-data.sql")
    void getCourseById_existingCourse_return200WithAgreedFields()throws Exception{
        mockMvc.perform(get("/courses/2"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(2))
                .andExpect(jsonPath("$.title").value("business management"))
                .andExpect(jsonPath("$.duration").value(6.0))
                .andExpect(jsonPath("$.price").value(200.0))
                .andExpect(jsonPath("$.imageUrl").value("testLink"))
                .andExpect(jsonPath("$.teacher").doesNotExist())
                .andExpect(jsonPath("$.course_code").doesNotExist());
    }

    @Test
    @Sql("/sql/test-course-data.sql")
    void getAllCourses_returnsCourseDtos()throws Exception{
        mockMvc.perform(get("/courses"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].id").value(2))
                .andExpect(jsonPath("$[0].title").value("business management"));
    }

    @Test
    void getCourseById_missingCourse_returns404WithMessage()throws Exception{
        mockMvc.perform(get("/courses/999999"))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.title").value("Course not found"))
                .andExpect(jsonPath("$.detail").value("the course was not found"));
    }
}
