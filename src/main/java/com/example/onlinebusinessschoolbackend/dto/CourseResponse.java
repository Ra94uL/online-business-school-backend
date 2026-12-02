package com.example.onlinebusinessschoolbackend.dto;

import com.example.onlinebusinessschoolbackend.entity.Course;

import java.time.LocalDateTime;

public record CourseResponse(Integer id, String courseCode, String title, String description, Double duration,
                             String durationUnit, Double price, String imageUrl,
                             LocalDateTime created, LocalDateTime lastUpdate) {

    public static CourseResponse from(Course c) {
        return new CourseResponse(c.getId(), c.getCourseCode(), c.getTitle(), c.getDescription(),
                c.getDuration(), c.getDurationUnit(), c.getPrice(), c.getImageUrl(),
                c.getCreated(), c.getLastUpdate());
    }
}
