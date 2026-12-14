package com.example.onlinebusinessschoolbackend.dto;

public record CourseModuleResponseDto(
        int id,
        String title,
        String description,
        int sequenceNumber
) {}
