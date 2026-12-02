package com.example.onlinebusinessschoolbackend.controller;

import com.example.onlinebusinessschoolbackend.entity.Account;
import com.example.onlinebusinessschoolbackend.repository.AccountRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.doThrow;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(AccountController.class)
class AccountControllerTest {

    @Autowired
    private MockMvc mvc;

    @MockitoBean
    private AccountRepository repository;

    @Test
    void createReturns201() throws Exception {
        when(repository.saveAndFlush(any(Account.class))).thenAnswer(i -> i.getArgument(0));

        mvc.perform(post("/api/accounts").contentType(MediaType.APPLICATION_JSON)
                        .content("{\"email\":\"anna@example.com\",\"passwordHash\":\"x\"}"))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.email").value("anna@example.com"));
    }

    @Test
    void createWithInvalidEmailReturns400() throws Exception {
        mvc.perform(post("/api/accounts").contentType(MediaType.APPLICATION_JSON)
                        .content("{\"email\":\"not-an-email\",\"passwordHash\":\"x\"}"))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.errors.email").exists());
    }

    @Test
    void duplicateEmailReturns409() throws Exception {
        when(repository.saveAndFlush(any(Account.class)))
                .thenThrow(new DataIntegrityViolationException("duplicate"));

        mvc.perform(post("/api/accounts").contentType(MediaType.APPLICATION_JSON)
                        .content("{\"email\":\"anna@example.com\",\"passwordHash\":\"x\"}"))
                .andExpect(status().isConflict());
    }

    @Test
    void deletingReferencedAccountReturns409() throws Exception {
        when(repository.existsById(1)).thenReturn(true);
        doThrow(new DataIntegrityViolationException("fk")).when(repository).deleteById(1);

        mvc.perform(delete("/api/accounts/1")).andExpect(status().isConflict());
    }
}
