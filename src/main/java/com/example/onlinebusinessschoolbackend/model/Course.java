package com.example.onlinebusinessschoolbackend.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.util.HashSet;
import java.util.Set;

@Entity
public class Course {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int course_id;

    @NotBlank
    @Size(max = 30)
    @Column(unique = true)
    private String course_code;

    @NotNull
    @NotBlank
    @Size(max = 100)
    @Column(nullable = false, length = 100)
    private String title;

    @NotNull
    @NotBlank
    @Size(max = 1000)
    @Column(nullable = false, length = 1000)
    private String description;



    @Column(nullable = false)
    private double duration;

    @Column(nullable = false)
    private double price;

    @Size(max = 300)
    @Column(length = 300)
    private String image_url;

    @Size(max = 50)
    private String duration_unit;

    @ManyToOne
    @JoinColumn(name = "admin_id")
    private Administrator admin_id;

    // Junction table Course & Teacher
    @ManyToMany
    @JoinTable(
            name = "CourseTeacher",
            joinColumns = @JoinColumn(name = "course_id"),
    inverseJoinColumns = @JoinColumn(name = "teacher_id" ))
    private Set<Teacher> teachers = new HashSet<>();


}
