package com.example.onlinebusinessschoolbackend.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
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
public class Teacher {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int teacher_id;

    @NotNull
    @NotBlank
    @Size(max = 100)
    @Column(nullable = false,length = 100)
    private String name;


    @NotNull
    @Size(max = 20)
    @Column(nullable = false,length = 20)
    private String phone_number;

    @NotBlank
    @NotNull
    @Size(max = 100)
    @Column(nullable = false,length = 100)
    private String subject;

    @NotBlank
    @NotNull
    @Size(max = 100)
    @Column(nullable = false,length = 100)
    private String country;

    @OneToOne
    @JoinColumn(name = "account_id", unique = true)
    private Account account_id;


}
