package com.example.onlinebusinessschoolbackend.mapper;

import com.example.onlinebusinessschoolbackend.dto.AssignmentResponseDto;
import com.example.onlinebusinessschoolbackend.model.Assignment;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

class AssignmentMapperTest {
    @Test
    void toDto_withDueDate_mapsAllFields(){
        LocalDate dueDate=LocalDate.of(2027,1,15);

        Assignment assignment= new Assignment();
        assignment.setAssignment_id(1);
        assignment.setTitle("Business plan");
        assignment.setDescription("Write short business plan blah blah");
        assignment.setDue_date(dueDate);

        AssignmentResponseDto dto=AssignmentMapper.toDto(assignment);

        assertEquals(1,dto.id());
        assertEquals("Business plan", dto.title());
        assertEquals("Write short business plan blah blah", dto.description());
        assertEquals(dueDate, dto.dueDate());
    }
    @Test
    void toDto_withoutDueDate_keepsDueDateNull(){
            Assignment assignment= new Assignment();
            assignment.setAssignment_id(2);
            assignment.setTitle("Reflection");
            assignment.setDescription("Reflection description");

            AssignmentResponseDto dto=AssignmentMapper.toDto(assignment);
            assertEquals(2,dto.id());
            assertNull(dto.dueDate());
    }
    @Test
    void toDto_returnsNullWhenAssignmentIsNull(){
        assertNull(AssignmentMapper.toDto(null));
    }
}
