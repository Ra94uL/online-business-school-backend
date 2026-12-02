package com.example.onlinebusinessschoolbackend.controller;

import com.example.onlinebusinessschoolbackend.model.Account;
import com.example.onlinebusinessschoolbackend.model.Administrator;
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
    public List<Administrator> getAll() {
        return repository.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Administrator> getById(@PathVariable Integer id) {
        return repository.findById(id).map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Administrator create(@Valid @RequestBody Administrator admin) {
        admin.setAdmin_id(0);
        admin.setAccount_id(findAccount(admin.getAccount_id()));
        return repository.saveAndFlush(admin);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Administrator> update(@PathVariable Integer id,
                                                @Valid @RequestBody Administrator r) {
        return repository.findById(id).map(a -> {
            a.setName(r.getName());
            a.setPhone_number(r.getPhone_number());
            a.setAccount_id(findAccount(r.getAccount_id()));
            return ResponseEntity.ok(repository.saveAndFlush(a));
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

    private Account findAccount(Account account) {
        if (account == null) {
            return null;
        }
        int accountId = account.getAccount_id();
        return accountRepository.findById(accountId).orElseThrow(() ->
                new ResponseStatusException(HttpStatus.BAD_REQUEST, "Account " + accountId + " not found"));
    }
}
