package com.example.onlinebusinessschoolbackend.controller;

import com.example.onlinebusinessschoolbackend.dto.CourseRequest;
import com.example.onlinebusinessschoolbackend.dto.CourseResponse;
import com.example.onlinebusinessschoolbackend.entity.Course;
import com.example.onlinebusinessschoolbackend.repository.CourseRepository;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/courses")
public class CourseController {

    private final CourseRepository repository;

    public CourseController(CourseRepository repository) {
        this.repository = repository;
    }

    @GetMapping
    public List<CourseResponse> getAll() {
        return repository.findAll().stream().map(CourseResponse::from).toList();
    }

    @GetMapping("/{id}")
    public ResponseEntity<CourseResponse> getById(@PathVariable Integer id) {
        return repository.findById(id).map(c -> ResponseEntity.ok(CourseResponse.from(c)))
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public CourseResponse create(@Valid @RequestBody CourseRequest r) {
        Course course = new Course(r.courseCode(), r.title(), r.description(), r.duration(),
                r.durationUnit(), r.price(), r.imageUrl());
        return CourseResponse.from(repository.saveAndFlush(course));
    }

    @PutMapping("/{id}")
    public ResponseEntity<CourseResponse> update(@PathVariable Integer id, @Valid @RequestBody CourseRequest r) {
        return repository.findById(id).map(c -> {
            c.setCourseCode(r.courseCode());
            c.setTitle(r.title());
            c.setDescription(r.description());
            c.setDuration(r.duration());
            c.setDurationUnit(r.durationUnit());
            c.setPrice(r.price());
            c.setImageUrl(r.imageUrl());
            return ResponseEntity.ok(CourseResponse.from(repository.saveAndFlush(c)));
        }).orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Integer id) {
        if (!repository.existsById(id)) {
            return ResponseEntity.notFound().build();
        }
        repository.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}
