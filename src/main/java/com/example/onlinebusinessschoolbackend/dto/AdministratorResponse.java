package com.example.onlinebusinessschoolbackend.dto;

import com.example.onlinebusinessschoolbackend.entity.Administrator;

import java.time.LocalDateTime;

public record AdministratorResponse(Integer id, String name, String phoneNumber, Integer accountId,
                                    LocalDateTime created, LocalDateTime lastUpdate) {

    public static AdministratorResponse from(Administrator a) {
        Integer accountId = a.getAccount() == null ? null : a.getAccount().getId();
        return new AdministratorResponse(a.getId(), a.getName(), a.getPhoneNumber(), accountId,
                a.getCreated(), a.getLastUpdate());
    }
}
