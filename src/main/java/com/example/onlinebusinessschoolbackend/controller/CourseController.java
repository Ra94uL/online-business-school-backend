package com.example.onlinebusinessschoolbackend.controller;

import com.example.onlinebusinessschoolbackend.model.Course;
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
    public List<Course> getAll() {
        return repository.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Course> getById(@PathVariable Integer id) {
        return repository.findById(id).map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Course create(@Valid @RequestBody Course course) {
        course.setCourse_id(0);
        return repository.saveAndFlush(course);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Course> update(@PathVariable Integer id, @Valid @RequestBody Course r) {
        return repository.findById(id).map(c -> {
            c.setCourse_code(r.getCourse_code());
            c.setTitle(r.getTitle());
            c.setDescription(r.getDescription());
            c.setDuration(r.getDuration());
            c.setDuration_unit(r.getDuration_unit());
            c.setPrice(r.getPrice());
            c.setImage_url(r.getImage_url());
            return ResponseEntity.ok(repository.saveAndFlush(c));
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
