
package com.example.onlinebusinessschoolbackend.dto;

import java.time.LocalDateTime;

public record LectureResponseDto(
        int id,
        String title,
        String description,
        LocalDateTime date,
        int durationMinutes,
        int sequenceNumber,
        String url
) {}
