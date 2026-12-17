package com.example.onlinebusinessschoolbackend.dto;

import java.time.LocalDate;

public record StudentResponseDto(
        int id,
        String name,
        LocalDate dateOfBirth,
        String phoneNumber,
        String country
) {}