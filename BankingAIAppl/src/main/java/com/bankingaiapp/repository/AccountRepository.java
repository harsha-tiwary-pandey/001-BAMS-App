package com.bankingaiapp.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.bankingaiapp.entity.Account;

public interface AccountRepository extends JpaRepository<Account, String> {
}
