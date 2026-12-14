package com.example.onlinebusinessschoolbackend.mapper;

import com.example.onlinebusinessschoolbackend.dto.CourseModuleResponseDto;
import com.example.onlinebusinessschoolbackend.model.CourseModule;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class CourseModuleMapperTest {

    @Test
    void toDto_mapsAllAgreedFields() {
        CourseModule module = new CourseModule();
        module.setModule_id(7);
        module.setTitle("Ekonomi Grund");
        module.setDescription("Introduktion till Ekonomi grunder.");
        module.setSequence_number(2);

        CourseModuleResponseDto dto = CourseModuleMapper.toDto(module);

        assertEquals(7, dto.id());
        assertEquals("Ekonomi Grund", dto.title());
        assertEquals("Introduktion till Ekonomi grunder.", dto.description());
        assertEquals(2, dto.sequenceNumber());
    }

    @Test
    void toDto_returnsNullWhenModuleIsNull() {
        assertNull(CourseModuleMapper.toDto(null));
    }
}
