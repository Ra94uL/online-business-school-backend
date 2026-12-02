package com.example.onlinebusinessschoolbackend.dto;

import com.example.onlinebusinessschoolbackend.entity.Teacher;

import java.time.LocalDateTime;

public record TeacherResponse(Integer id, String name, String phoneNumber, String subject, String country,
                              LocalDateTime created, LocalDateTime lastUpdate) {

    public static TeacherResponse from(Teacher t) {
        return new TeacherResponse(t.getId(), t.getName(), t.getPhoneNumber(), t.getSubject(),
                t.getCountry(), t.getCreated(), t.getLastUpdate());
    }
}
