package com.example.onlinebusinessschoolbackend.dto;

public record CourseResponseDto(
        int id,
        String code,
        String title,
        String description,
        double duration,
        String durationUnit,
        double price,
        String imageUrl
) {}