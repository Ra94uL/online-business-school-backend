package com.example.onlinebusinessschoolbackend.dto;

import com.example.onlinebusinessschoolbackend.entity.Account;

import java.time.LocalDateTime;

public record AccountResponse(Integer id, String email, LocalDateTime created, LocalDateTime lastUpdate) {

    public static AccountResponse from(Account a) {
        return new AccountResponse(a.getId(), a.getEmail(), a.getCreated(), a.getLastUpdate());
    }
}
