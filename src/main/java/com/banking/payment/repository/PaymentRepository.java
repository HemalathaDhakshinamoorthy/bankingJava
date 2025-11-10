package com.banking.payment.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.banking.payment.Entity.Account;

public interface PaymentRepository extends JpaRepository<Account, Integer>{

	List<Account> findByStatus(String accountStatus);

}
