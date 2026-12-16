package com.example.onlinebusinessschoolbackend.dto;

import java.time.LocalDate;

public record AssignmentResponseDto(
        int id,
        String title,
        String description,
        LocalDate dueDate
){}
