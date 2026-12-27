package com.bankingaiapp.repository;

import java.util.List;

import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import com.bankingaiapp.entity.BankingTransaction;

public interface TransactionRepository extends JpaRepository<BankingTransaction, Long> {

    List<BankingTransaction> findByAccount_AccountNumberOrderByTransactionDateDescIdDesc(
            String accountNumber, Pageable pageable);
}
