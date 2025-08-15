package com.cloudbank.cloudbank.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.cloudbank.cloudbank.model.Transaction;
import com.cloudbank.cloudbank.repository.TransactionRepository;

@Service
public class TransactionService {

    private final TransactionRepository transactionRepository;

    public TransactionService(TransactionRepository transactionRepository) {
        this.transactionRepository = transactionRepository;
    }

    public void saveTransaction(Transaction transaction) {
        transactionRepository.save(transaction);
    }

    public List<Transaction> getTransactionsByUserId(Long userId) {
        return transactionRepository.findByUser_Id(userId);
    }
}
