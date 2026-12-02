package com.example.onlinebusinessschoolbackend.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;
import jakarta.validation.constraints.Size;

public record CourseRequest(
        @Size(max = 30) String courseCode,
        @NotBlank @Size(max = 100) String title,
        @NotBlank @Size(max = 1000) String description,
        @NotNull @PositiveOrZero Double duration,
        @Size(max = 50) String durationUnit,
        @NotNull @PositiveOrZero Double price,
        @Size(max = 300) String imageUrl) {
}
