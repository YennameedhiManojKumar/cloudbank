package com.cloudbank.cloudbank.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.cloudbank.cloudbank.enumeration.TransactionStatus;
import com.cloudbank.cloudbank.model.BankDetails;
import com.cloudbank.cloudbank.model.Transaction;
import com.cloudbank.cloudbank.model.User;
import com.cloudbank.cloudbank.repository.BankDetailsRepository;

import jakarta.transaction.Transactional;

@Service
public class BankDetailsService {

    private final BankDetailsRepository bankDetailsRepository;
    private final UserService userService;
    private final TransactionService transactionService;

    public BankDetailsService(BankDetailsRepository bankDetailsRepository, UserService userService,
            TransactionService transactionService) {
        this.bankDetailsRepository = bankDetailsRepository;
        this.userService = userService;
        this.transactionService = transactionService;
    }

    public BankDetails getBankDetailsByAccountNumber(String accountNumber) {
        return bankDetailsRepository.findByAccountNumber(accountNumber).orElseThrow(
                () -> new IllegalArgumentException("Bank details not found for account number: " + accountNumber));
    }

    @Transactional
    public void transferFunds(String fromAccountNumber, String toAccountNumber, double amount) {
        BankDetails fromAccount = getBankDetailsByAccountNumber(fromAccountNumber);
        BankDetails toAccount = getBankDetailsByAccountNumber(toAccountNumber);

        if (fromAccount.getBalance() < amount) {
            throw new IllegalArgumentException("Insufficient funds in account: " + fromAccountNumber);
        }

        if (amount <= 0) {
            throw new IllegalArgumentException("Transfer amount must be greater than zero.");
        }

        fromAccount.setBalance(fromAccount.getBalance() - amount);
        toAccount.setBalance(toAccount.getBalance() + amount);

        bankDetailsRepository.save(fromAccount);
        bankDetailsRepository.save(toAccount);

        Transaction transaction = new Transaction();
        transaction.setUser(fromAccount.getUser());
        transaction.setFromAccount(fromAccount);
        transaction.setToAccount(toAccount);
        transaction.setAmount(amount);
        transaction.setStatus(TransactionStatus.SUCCESS);

        transactionService.saveTransaction(transaction);

    }

    public BankDetails newBankAccount(Long userId) {
        User user = userService.getUserById(userId);

        BankDetails newAccount = new BankDetails();

        newAccount.setUser(user);

        newAccount.setBalance(0.0);

        return bankDetailsRepository.save(newAccount);
    }

    public List<BankDetails> findBankDetailsByUserId(Long userId) {
        return bankDetailsRepository.findByUser_Id(userId);
    }

    public void deleteBankDetailsByAccountNumber(String accountNumber) {
        bankDetailsRepository.deleteByAccountNumber(accountNumber);
    }

}
