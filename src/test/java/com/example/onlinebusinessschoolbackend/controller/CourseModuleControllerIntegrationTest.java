package com.example.onlinebusinessschoolbackend.controller;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.test.context.jdbc.Sql;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.transaction.annotation.Transactional;

import static org.hamcrest.Matchers.contains;
import static org.hamcrest.Matchers.hasSize;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
@Transactional
public class CourseModuleControllerIntegrationTest {

    @Autowired
    private MockMvc mockMvc;

    @Test
    @Sql("/sql/test-lecture-data.sql")
    void getModulesByCourseId_existingCourse_returnsOnlyItsModulesInSequenceOrder() throws Exception {
        mockMvc.perform(get("/courses/100/modules"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$", hasSize(3)))
                .andExpect(jsonPath("$[*].id", contains(101, 100, 102)))
                .andExpect(jsonPath("$[*].sequenceNumber", contains(1, 2, 3)))
                .andExpect(jsonPath("$[0].title").value("Marketing"))
                .andExpect(jsonPath("$[0].description").value("First module"))
                .andExpect(jsonPath("$[0].course").doesNotExist());
    }

    @Test
    @Sql("/sql/test-lecture-data.sql")
    void getModulesByCourseId_courseWithoutModules_returnsEmptyList() throws Exception {
        mockMvc.perform(get("/courses/102/modules"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$").isArray())
                .andExpect(jsonPath("$").isEmpty());
    }

    @Test
    void getModulesByCourseId_missingCourse_returns404WithMessage() throws Exception {
        mockMvc.perform(get("/courses/999999/modules"))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.title").value("Course not found"))
                .andExpect(jsonPath("$.detail").value("the course was not found"));
    }
}
