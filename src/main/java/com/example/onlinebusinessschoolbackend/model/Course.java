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

import java.util.HashSet;
import java.util.Set;

@Entity
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class Course {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int course_id;

    @Size(max = 30)
    @Column(unique = true, length = 30)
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
    @Column(length = 50)
    private String duration_unit;

    @ManyToOne
    @JoinColumn(name = "teacher_id")
    private Teacher teacher;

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
