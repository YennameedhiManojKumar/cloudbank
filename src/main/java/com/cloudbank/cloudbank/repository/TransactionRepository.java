package com.cloudbank.cloudbank.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.cloudbank.cloudbank.model.Transaction;

public interface TransactionRepository extends JpaRepository<Transaction, Long> {

    public List<Transaction> findByUser_Id(Long userId);
}
