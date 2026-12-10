
package com.example.onlinebusinessschoolbackend.mapper;

import com.example.onlinebusinessschoolbackend.dto.LectureResponseDto;
import com.example.onlinebusinessschoolbackend.model.Lecture;

public final class LectureMapper {

    private LectureMapper() {}

    public static LectureResponseDto toDto(Lecture lecture) {
        if (lecture == null) {
            return null;
        }

        return new LectureResponseDto(
                lecture.getLecture_id(),
                lecture.getLecture_title(),
                lecture.getLecture_description(),
                lecture.getLecture_date(),
                lecture.getDuration_minutes(),
                lecture.getLecture_sequence_number(),
                lecture.getLecture_url()
        );
    }
}
