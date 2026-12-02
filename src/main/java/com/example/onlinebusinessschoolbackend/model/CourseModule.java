package com.example.onlinebusinessschoolbackend.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class CourseModule {

    @Id
    @GeneratedValue( strategy = GenerationType.IDENTITY)
    private int module_id;

    @NotBlank
    @Size(max = 100)
    @Column(nullable = false, length = 100)
    private String title;

    @NotBlank
    @Size(max = 300)
    @Column(nullable = false, length = 300)
    private String description;


    @Column(nullable = false)
    private int sequence_number;

    @ManyToOne
    @JoinColumn(name = "course_id",nullable = false)
    private Course course;
}
