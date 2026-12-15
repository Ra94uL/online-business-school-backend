package com.example.onlinebusinessschoolbackend.mapper;

import com.example.onlinebusinessschoolbackend.dto.CourseResponseDto;
import com.example.onlinebusinessschoolbackend.model.Course;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class CourseMapperTest {

    @Test
    void toDto_mapsAllAgreedFields() {
        Course course = new Course();
        course.setCourse_id(1);
        course.setCourse_code("JAVA101");
        course.setTitle("Java Basics");
        course.setDescription("Introduction to Java");
        course.setDuration(10);
        course.setDuration_unit("WEEKS");
        course.setPrice(4999.0);
        course.setImage_url("https://example.com/java.png");

        CourseResponseDto dto = CourseMapper.toDto(course);

        assertEquals(1, dto.id());
        assertEquals("JAVA101", dto.code());
        assertEquals("Java Basics", dto.title());
        assertEquals("Introduction to Java", dto.description());
        assertEquals(10, dto.duration());
        assertEquals("WEEKS", dto.durationUnit());
        assertEquals(4999.0, dto.price());
        assertEquals("https://example.com/java.png", dto.imageUrl());
    }

    @Test
    void toDto_returnsNullWhenCourseIsNull() {
        assertNull(CourseMapper.toDto(null));
    }
}