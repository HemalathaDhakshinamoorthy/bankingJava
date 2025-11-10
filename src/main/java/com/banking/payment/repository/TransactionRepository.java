package com.banking.payment.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.banking.payment.Entity.Transaction;

public interface TransactionRepository extends JpaRepository<Transaction, Integer>{

	List<Transaction> findByAccountId(int accountId);

}
