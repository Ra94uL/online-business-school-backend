package com.example.onlinebusinessschoolbackend.controller;

import com.example.onlinebusinessschoolbackend.dto.TeacherRequest;
import com.example.onlinebusinessschoolbackend.dto.TeacherResponse;
import com.example.onlinebusinessschoolbackend.entity.Teacher;
import com.example.onlinebusinessschoolbackend.repository.TeacherRepository;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/teachers")
public class TeacherController {

    private final TeacherRepository repository;

    public TeacherController(TeacherRepository repository) {
        this.repository = repository;
    }

    @GetMapping
    public List<TeacherResponse> getAll() {
        return repository.findAll().stream().map(TeacherResponse::from).toList();
    }

    @GetMapping("/{id}")
    public ResponseEntity<TeacherResponse> getById(@PathVariable Integer id) {
        return repository.findById(id).map(t -> ResponseEntity.ok(TeacherResponse.from(t)))
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public TeacherResponse create(@Valid @RequestBody TeacherRequest r) {
        Teacher teacher = new Teacher(r.name(), r.phoneNumber(), r.subject(), r.country());
        return TeacherResponse.from(repository.saveAndFlush(teacher));
    }

    @PutMapping("/{id}")
    public ResponseEntity<TeacherResponse> update(@PathVariable Integer id, @Valid @RequestBody TeacherRequest r) {
        return repository.findById(id).map(t -> {
            t.setName(r.name());
            t.setPhoneNumber(r.phoneNumber());
            t.setSubject(r.subject());
            t.setCountry(r.country());
            return ResponseEntity.ok(TeacherResponse.from(repository.saveAndFlush(t)));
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
