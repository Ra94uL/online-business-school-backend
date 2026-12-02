package com.example.onlinebusinessschoolbackend.repository;

import com.example.onlinebusinessschoolbackend.entity.Account;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AccountRepository extends JpaRepository<Account, Integer> {
}
