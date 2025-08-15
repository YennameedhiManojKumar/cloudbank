package com.cloudbank.cloudbank.controller;

import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.cloudbank.cloudbank.dto.TransferRequest;
import com.cloudbank.cloudbank.model.BankDetails;
import com.cloudbank.cloudbank.service.BankDetailsService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

@RestController
@RequestMapping("/bank-details")
public class BankDetailsController {

    private final BankDetailsService bankDetailsService;

    public BankDetailsController(BankDetailsService bankDetailsService) {
        this.bankDetailsService = bankDetailsService;
    }

    @GetMapping("/account-number")
    public BankDetails getBankDetailsByAccountNumber(@RequestParam String accountNumber) {
        return bankDetailsService.getBankDetailsByAccountNumber(accountNumber);
    }

    @PostMapping("/transfer")
    public void transferFunds(@RequestBody TransferRequest transferRequest) {
        bankDetailsService.transferFunds(
                transferRequest.getFromAccountNumber(),
                transferRequest.getToAccountNumber(),
                transferRequest.getAmount());
    }

    @PostMapping("/new-account/{userId}")
    public BankDetails newBankAccount(@PathVariable Long userId) {
        return bankDetailsService.newBankAccount(userId);
    }

    @GetMapping("/user-Id/{userId}")
    public List<BankDetails> getBankDetailsByUserId(@PathVariable Long userId) {
        return (List<BankDetails>) bankDetailsService.findBankDetailsByUserId(userId);
    }

    @DeleteMapping("/delete/{accountNumber}")
    public void deleteBankDetailsByAccountNumber(@PathVariable String accountNumber) {
        bankDetailsService.deleteBankDetailsByAccountNumber(accountNumber);
    }

}
