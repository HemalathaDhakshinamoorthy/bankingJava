package com.banking.payment.utils;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.banking.payment.repository.PaymentRepository;

@Component
public class PaymentUtils {

	@Autowired
	private PaymentRepository paymentRepository;
	
	public boolean hasSufficientBalance(int accountIdFrom, double amountToTransfer) {
		return paymentRepository.findById(accountIdFrom).get().getBalance() >= amountToTransfer;
	}
	
	public boolean isValidAccount(int accountId) {
		return !paymentRepository.findById(accountId).isEmpty();
	}
}
