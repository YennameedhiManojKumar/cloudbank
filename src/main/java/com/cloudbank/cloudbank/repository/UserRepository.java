package com.cloudbank.cloudbank.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.cloudbank.cloudbank.model.User;

public interface UserRepository extends JpaRepository<User, Long> {
    boolean existsByUsername(String username);

    boolean existsByEmail(String email);

    boolean existsByPhoneNumber(String phoneNumber);

    Optional<User> findByBankDetailsAccountNumber(String accountNumber);

    Optional<User> findByUsername(String username);
}
