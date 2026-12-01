package com.example.onlinebusinessschoolbackend.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.Instant;

@Entity
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class Administrator {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private int admin_id;

    @NotBlank
    @NotNull
    @Max(100)
    @Column(nullable = false, length = 100)
    private String name;

    @Max(20)
    @Column(length = 20)
    private String phone_number;

    @OneToOne
    @JoinColumn(name = "account_id")
    @Column(unique = true)
    private Account account_id;

    @Column(insertable = false, updatable = false)
    private Instant created;

    @Column(insertable = false,updatable = false)
    private Instant lastUpdate;
}
