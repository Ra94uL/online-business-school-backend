package com.example.onlinebusinessschoolbackend.controller;

import com.example.onlinebusinessschoolbackend.dto.AccountRequest;
import com.example.onlinebusinessschoolbackend.dto.AccountResponse;
import com.example.onlinebusinessschoolbackend.entity.Account;
import com.example.onlinebusinessschoolbackend.repository.AccountRepository;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/accounts")
public class AccountController {

    private final AccountRepository repository;

    public AccountController(AccountRepository repository) {
        this.repository = repository;
    }

    @GetMapping
    public List<AccountResponse> getAll() {
        return repository.findAll().stream().map(AccountResponse::from).toList();
    }

    @GetMapping("/{id}")
    public ResponseEntity<AccountResponse> getById(@PathVariable Integer id) {
        return repository.findById(id).map(a -> ResponseEntity.ok(AccountResponse.from(a)))
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public AccountResponse create(@Valid @RequestBody AccountRequest r) {
        Account account = new Account(r.email(), r.passwordHash());
        return AccountResponse.from(repository.saveAndFlush(account));
    }

    @PutMapping("/{id}")
    public ResponseEntity<AccountResponse> update(@PathVariable Integer id, @Valid @RequestBody AccountRequest r) {
        return repository.findById(id).map(a -> {
            a.setEmail(r.email());
            a.setPasswordHash(r.passwordHash());
            return ResponseEntity.ok(AccountResponse.from(repository.saveAndFlush(a)));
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
