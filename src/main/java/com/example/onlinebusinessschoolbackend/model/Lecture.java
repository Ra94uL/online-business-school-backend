package com.example.onlinebusinessschoolbackend.model;


import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class Lecture {

    @Id
    @GeneratedValue( strategy = GenerationType.IDENTITY)
    private int lecture_id;

    @NotBlank
    @Size(max = 300)
    @Column(nullable = false, length = 300)
    private String lecture_title;

    @NotBlank
    @Size(max = 300)
    @Column(nullable = false, length = 300)
    private String lecture_description;

    private LocalDateTime lecture_date;

    @Column(nullable = false)
    private int duration_minutes;

    @Column(nullable = false)
    private int lecture_sequence_number;

    @Size(max = 300)
    private String lecture_url;

    @ManyToOne
    @JoinColumn(name = "module_id", nullable = false)
    private CourseModule courseModule;


}
