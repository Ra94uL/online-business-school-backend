package com.example.onlinebusinessschoolbackend.controller;

import com.example.onlinebusinessschoolbackend.dto.AdministratorRequest;
import com.example.onlinebusinessschoolbackend.dto.AdministratorResponse;
import com.example.onlinebusinessschoolbackend.entity.Account;
import com.example.onlinebusinessschoolbackend.entity.Administrator;
import com.example.onlinebusinessschoolbackend.repository.AccountRepository;
import com.example.onlinebusinessschoolbackend.repository.AdministratorRepository;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@RestController
@RequestMapping("/api/administrators")
public class AdministratorController {

    private final AdministratorRepository repository;
    private final AccountRepository accountRepository;

    public AdministratorController(AdministratorRepository repository, AccountRepository accountRepository) {
        this.repository = repository;
        this.accountRepository = accountRepository;
    }

    @GetMapping
    public List<AdministratorResponse> getAll() {
        return repository.findAll().stream().map(AdministratorResponse::from).toList();
    }

    @GetMapping("/{id}")
    public ResponseEntity<AdministratorResponse> getById(@PathVariable Integer id) {
        return repository.findById(id).map(a -> ResponseEntity.ok(AdministratorResponse.from(a)))
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public AdministratorResponse create(@Valid @RequestBody AdministratorRequest r) {
        Administrator admin = new Administrator(r.name(), r.phoneNumber());
        admin.setAccount(findAccount(r.accountId()));
        return AdministratorResponse.from(repository.saveAndFlush(admin));
    }

    @PutMapping("/{id}")
    public ResponseEntity<AdministratorResponse> update(@PathVariable Integer id,
                                                        @Valid @RequestBody AdministratorRequest r) {
        return repository.findById(id).map(a -> {
            a.setName(r.name());
            a.setPhoneNumber(r.phoneNumber());
            a.setAccount(findAccount(r.accountId()));
            return ResponseEntity.ok(AdministratorResponse.from(repository.saveAndFlush(a)));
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

    private Account findAccount(Integer accountId) {
        if (accountId == null) {
            return null;
        }
        return accountRepository.findById(accountId).orElseThrow(() ->
                new ResponseStatusException(HttpStatus.BAD_REQUEST, "Account " + accountId + " not found"));
    }
}
