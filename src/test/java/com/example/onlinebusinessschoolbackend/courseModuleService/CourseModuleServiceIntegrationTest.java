package com.example.onlinebusinessschoolbackend.courseModuleService;

import com.example.onlinebusinessschoolbackend.model.CourseModule;
import com.example.onlinebusinessschoolbackend.service.CourseModuleService;
import jakarta.transaction.Transactional;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.jdbc.Sql;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

@SpringBootTest
public class CourseModuleServiceIntegrationTest {

    @Autowired
    private CourseModuleService courseModuleService;

    @Test
    @Sql("/sql/test-database-data.sql")
    @Transactional
    public void getModulesForACourse(){

        List<CourseModule> modules = courseModuleService.findModulesByCourseId(100);


        assertEquals(3,modules.size());
    }

    @Test
    @Sql("/sql/test-database-data.sql")
    @Transactional
    public void returnsModulesInSequenceOrder(){

        List<CourseModule> modules = courseModuleService.findModulesByCourseId(100);

        List<Integer> actualIds = new ArrayList<>();

        for (CourseModule module : modules){

            actualIds.add(module.getModule_id());
        }

        assertEquals(List.of(101,100,102),actualIds);
    }

    @Test
    @Sql("/sql/test-database-data.sql")
    @Transactional
    public void returnsEmptyListWhenCourseHasNoModules(){

        List<CourseModule> modules = courseModuleService.findModulesByCourseId(102);

        assertTrue(modules.isEmpty());
    }











}
