package com.banking.payment.service;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.banking.payment.Entity.Account;
import com.banking.payment.Entity.Transaction;
import com.banking.payment.repository.PaymentRepository;
import com.banking.payment.repository.TransactionRepository;
import com.banking.payment.utils.PaymentUtils;

@Service
public class PaymentService {

	@Autowired
	private PaymentRepository amountRepository;
	
	@Autowired
	private TransactionRepository transactionRepository;
	
	@Autowired
	private PaymentUtils paymentUtils;
	
	
	public String transfer(int accountFrom, int accountTo, double amount) {
		String status = "";
		if(!paymentUtils.isValidAccount(accountFrom)) {
			status = "Invalid FROM account";
			
		} else if(!paymentUtils.isValidAccount(accountTo)) {
			status = "Invalid TO account";
		} else if(!paymentUtils.hasSufficientBalance(accountFrom, amount)) {
			status = "Insufficient funds available";
		} else {
			makeTransaction(accountFrom, amount, "DEBIT");
			makeTransaction(accountTo, amount, "CREDIT");
			status = "Trasaction success";
		}
		return status;
	}
	
	private void makeTransaction(int accountId, double amount, String type) {
		Account account = amountRepository.findById(accountId).orElse(null);
		if("DEBIT".equals(type)) {
			account.setBalance(account.getBalance() - amount);
		} else if("CREDIT".equals(type)) {
			account.setBalance(account.getBalance() + amount);
		}
		account.setStatus("ACTIVE");
		DateTimeFormatter dtf = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");  
		Transaction transaction = new Transaction(account.getAccountId(), amount, account.getCurrency(), type, dtf.format(LocalDateTime.now()));
		transactionRepository.save(transaction);
		
	}
}
