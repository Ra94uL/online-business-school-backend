package com.example.onlinebusinessschoolbackend.controller;

import com.example.onlinebusinessschoolbackend.entity.Teacher;
import com.example.onlinebusinessschoolbackend.repository.TeacherRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import java.util.List;
import java.util.Optional;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(TeacherController.class)
class TeacherControllerTest {

    private static final String VALID_BODY = """
            {"name":"Anna Svensson","phoneNumber":"0701234567","subject":"Ekonomi","country":"Sverige"}
            """;

    @Autowired
    private MockMvc mvc;

    @MockitoBean
    private TeacherRepository repository;

    private Teacher teacher() {
        return new Teacher("Anna Svensson", "0701234567", "Ekonomi", "Sverige");
    }

    @Test
    void getAllReturnsList() throws Exception {
        when(repository.findAll()).thenReturn(List.of(teacher()));

        mvc.perform(get("/api/teachers"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].name").value("Anna Svensson"));
    }

    @Test
    void getByIdReturns404WhenMissing() throws Exception {
        when(repository.findById(999)).thenReturn(Optional.empty());

        mvc.perform(get("/api/teachers/999")).andExpect(status().isNotFound());
    }

    @Test
    void createReturns201() throws Exception {
        when(repository.saveAndFlush(any(Teacher.class))).thenAnswer(i -> i.getArgument(0));

        mvc.perform(post("/api/teachers").contentType(MediaType.APPLICATION_JSON).content(VALID_BODY))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.subject").value("Ekonomi"));
    }

    @Test
    void createWithBlankFieldsReturns400() throws Exception {
        mvc.perform(post("/api/teachers").contentType(MediaType.APPLICATION_JSON)
                        .content("{\"name\":\"\",\"phoneNumber\":\"070\"}"))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.errors.name").exists())
                .andExpect(jsonPath("$.errors.subject").exists())
                .andExpect(jsonPath("$.errors.country").exists());

        verify(repository, never()).saveAndFlush(any());
    }

    @Test
    void updateUpdatesExistingTeacher() throws Exception {
        when(repository.findById(1)).thenReturn(Optional.of(teacher()));
        when(repository.saveAndFlush(any(Teacher.class))).thenAnswer(i -> i.getArgument(0));

        mvc.perform(put("/api/teachers/1").contentType(MediaType.APPLICATION_JSON)
                        .content(VALID_BODY.replace("Sverige", "Norge")))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.country").value("Norge"));
    }

    @Test
    void updateReturns404WhenMissing() throws Exception {
        when(repository.findById(999)).thenReturn(Optional.empty());

        mvc.perform(put("/api/teachers/999").contentType(MediaType.APPLICATION_JSON).content(VALID_BODY))
                .andExpect(status().isNotFound());
    }

    @Test
    void deleteReturns204AndDeletes() throws Exception {
        when(repository.existsById(1)).thenReturn(true);

        mvc.perform(delete("/api/teachers/1")).andExpect(status().isNoContent());

        verify(repository).deleteById(1);
    }

    @Test
    void deleteReturns404WhenMissing() throws Exception {
        when(repository.existsById(999)).thenReturn(false);

        mvc.perform(delete("/api/teachers/999")).andExpect(status().isNotFound());
    }
}
