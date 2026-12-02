package com.example.onlinebusinessschoolbackend.repository;

import com.example.onlinebusinessschoolbackend.model.Teacher;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TeacherRepository extends JpaRepository<Teacher, Integer> {
}
