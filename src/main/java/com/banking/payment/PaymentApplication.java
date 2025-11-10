package com.banking.payment;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import com.banking.payment.Entity.Account;
import com.banking.payment.Entity.Transaction;
import com.banking.payment.repository.PaymentRepository;

@SpringBootApplication
public class PaymentApplication implements CommandLineRunner{

	@Autowired
	private PaymentRepository paymentRepository;
	
	public static void main(String[] args) {
		SpringApplication.run(PaymentApplication.class, args);
	}

	@Override
	public void run(String... args) throws Exception {
		paymentRepository.save(new Account(111, 100000.0, "INR", "NEW"));
		paymentRepository.save(new Account(222, 900000.0, "INR", "NEW"));
		paymentRepository.save(new Account(333, 0.0, "INR", "DELETED"));
		paymentRepository.save(new Account(444, 0.0, "INR", "DELETED"));
	}

}
