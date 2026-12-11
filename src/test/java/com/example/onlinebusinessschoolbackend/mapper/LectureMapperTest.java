
package com.example.onlinebusinessschoolbackend.mapper;

import com.example.onlinebusinessschoolbackend.dto.LectureResponseDto;
import com.example.onlinebusinessschoolbackend.model.Lecture;
import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;

import static org.junit.jupiter.api.Assertions.*;

class LectureMapperTest {

    @Test
    void shouldMapLectureToDto() {

        LocalDateTime date = LocalDateTime.of(2026, 12, 10, 10, 0);

        Lecture lecture = new Lecture();

        lecture.setLecture_id(1);
        lecture.setLecture_title("Introduction to Business");
        lecture.setLecture_description("Introduction to business management");
        lecture.setLecture_date(date);
        lecture.setDuration_minutes(45);
        lecture.setLecture_sequence_number(2);
        lecture.setLecture_url("https://example.com/lecture");

        LectureResponseDto dto = LectureMapper.toDto(lecture);

        assertEquals(1, dto.id());
        assertEquals("Introduction to Business", dto.title());
        assertEquals("Introduction to business management", dto.description());
        assertEquals(date, dto.date());
        assertEquals(45, dto.durationMinutes());
        assertEquals(2, dto.sequenceNumber());
        assertEquals("https://example.com/lecture", dto.url());
    }

    @Test
    void shouldReturnNullWhenLectureIsNull() {
        assertNull(LectureMapper.toDto(null));
    }

    @Test
    void shouldContainOnlyRequiredFields() {
        assertEquals(7, LectureResponseDto.class
                .getRecordComponents().length);
    }
}
