package com.banking.payment.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;

import com.banking.payment.Entity.Account;
import com.banking.payment.Entity.Transaction;
import com.banking.payment.Exception.PaymentException;
import com.banking.payment.repository.PaymentRepository;
import com.banking.payment.repository.TransactionRepository;
import com.banking.payment.service.PaymentService;

@RestController
//@RequestMapping("/payment/v1/")
@CrossOrigin(origins = "*")
public class PaymentController {
	
	@Autowired
	private PaymentRepository paymentRepository;
	
	@Autowired
	private TransactionRepository transactionRepository;
	
	@Autowired
	private PaymentService service;
	
	@GetMapping("/allAccounts")
	public List<Account> getAllAccounts() {
		return paymentRepository.findAll();
	}
	
	@GetMapping("/getAccountsByStatus/{accountStatus}")
	public List<Account> getAccountByStatus(@PathVariable String accountStatus) {
		return paymentRepository.findByStatus(accountStatus);
	}
	
	@GetMapping("/checkBalance/{accountId}")
	public ResponseEntity<Account> checkbalance(@PathVariable int accountId) {
		return ResponseEntity.ok(paymentRepository.findById(accountId)
				.orElseThrow(() -> new PaymentException("Account does not exist")));
	}
	
	@PostMapping("/transfer/{accountIdFrom}/{accountIdTo}/{amount}")
	public String transfer(@PathVariable int accountIdFrom, @PathVariable int accountIdTo, @PathVariable double amount) {
		return service.transfer(accountIdFrom, accountIdTo, amount);
	}
	
	@GetMapping("/getMiniStatement/{accountId}")
	public List<Transaction> getMiniStatement(@PathVariable int accountId) {
		return transactionRepository.findByAccountId(accountId);
	}

}
