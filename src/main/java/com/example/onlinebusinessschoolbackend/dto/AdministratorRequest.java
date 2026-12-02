package com.example.onlinebusinessschoolbackend.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record AdministratorRequest(
        @NotBlank @Size(max = 100) String name,
        @Size(max = 20) String phoneNumber,
        Integer accountId) {
}
