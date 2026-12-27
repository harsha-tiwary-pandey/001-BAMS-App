package com.bankingaiapp.tools;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Component;

import com.bankingaiapp.entity.Account;
import com.bankingaiapp.entity.BankingTransaction;
import com.bankingaiapp.repository.AccountRepository;
import com.bankingaiapp.repository.TransactionRepository;
import org.springframework.ai.tool.annotation.Tool;
import org.springframework.ai.tool.annotation.ToolParam;

@Component
public class BankingTools {

    private final AccountRepository accountRepository;
    private final TransactionRepository transactionRepository;

    public BankingTools(AccountRepository accountRepository, TransactionRepository transactionRepository) {
        this.accountRepository = accountRepository;
        this.transactionRepository = transactionRepository;
    }

    @Tool(description = "Get the customer's name and account type for a bank account.")
    public String getAccountDetails(
            @ToolParam(description = "The bank account number") String accountNumber) {
        return accountRepository.findById(accountNumber)
                .map(account -> account.getCustomerName() + " has a "
                        + account.getAccountType() + " account.")
                .orElse("No account found for " + accountNumber + ".");
    }

    @Tool(description = "Get the current balance for a bank account.")
    public String getBalance(
            @ToolParam(description = "The bank account number") String accountNumber) {
        return accountRepository.findById(accountNumber)
                .map(Account::getBalance)
                .map(balance -> "Current balance: $" + balance.toPlainString())
                .orElse("No account found for " + accountNumber + ".");
    }

    @Tool(description = "Get the most recent transactions for a bank account. Return no more than 10.")
    public List<Transaction> getTransactionDetails(
            @ToolParam(description = "The bank account number") String accountNumber,
            @ToolParam(description = "How many recent transactions to return, from 1 to 10") int limit) {
        int safeLimit = Math.max(1, Math.min(limit, 10));
        return transactionRepository
                .findByAccount_AccountNumberOrderByTransactionDateDescIdDesc(
                        accountNumber, PageRequest.of(0, safeLimit))
                .stream()
                .map(transaction -> new Transaction(
                        transaction.getTransactionDate(),
                        transaction.getTransactionType(),
                        transaction.getDescription(),
                        transaction.getAmount()))
                .toList();
    }

    public record Transaction(LocalDate date, String type, String description, BigDecimal amount) {
    }
}
