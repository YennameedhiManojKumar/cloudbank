package com.cloudbank.cloudbank.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.transaction.annotation.Transactional;

import com.cloudbank.cloudbank.model.BankDetails;

public interface BankDetailsRepository extends JpaRepository<BankDetails, Long> {

    Optional<BankDetails> findByAccountNumber(String accountNumber);

    List<BankDetails> findByUser_Id(Long userId);

    @Transactional
    void deleteByAccountNumber(String accountNumber);
}