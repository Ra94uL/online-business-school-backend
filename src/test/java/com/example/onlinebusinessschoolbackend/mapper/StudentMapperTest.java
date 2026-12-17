package com.example.onlinebusinessschoolbackend.mapper;

import com.example.onlinebusinessschoolbackend.dto.StudentResponseDto;
import com.example.onlinebusinessschoolbackend.model.Student;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class StudentMapperTest {

    @Test
    void toDto_mapsAllAgreedFields() {
        Student student = new Student();

        student.setStudent_id(1);
        student.setName("Test Student");
        student.setDate_of_birth(LocalDate.of(2000, 5, 15));
        student.setPhone_number("0701234567");
        student.setCountry("Sweden");

        StudentResponseDto dto = StudentMapper.toDto(student);

        assertEquals(1, dto.id());
        assertEquals("Test Student", dto.name());
        assertEquals(LocalDate.of(2000, 5, 15), dto.dateOfBirth());
        assertEquals("0701234567", dto.phoneNumber());
        assertEquals("Sweden", dto.country());
    }

    @Test
    void toDto_returnsNullWhenStudentIsNull() {
        assertNull(StudentMapper.toDto(null));
    }

    @Test
    void dto_containsOnlyAgreedFields() {
        List<String> fields = Arrays.stream(
                StudentResponseDto.class.getRecordComponents()
        ).map(component -> component.getName()).toList();

        assertEquals(
                List.of("id", "name", "dateOfBirth",
                        "phoneNumber", "country"),
                fields
        );
    }
}