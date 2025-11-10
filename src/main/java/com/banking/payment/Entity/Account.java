package com.banking.payment.Entity;

import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table
public class Account {

	@Id
	private int id;
	private double balance;
	private String currency;
	private String status;

	public Account() {
		
	}
	public Account(int id, double balance, String currency, String status) {
		super();
		this.id = id;
		this.balance = balance;
		this.currency = currency;
		this.status = status;
	}
	public int getAccountId() {
		return id;
	}
	public void setAccountId(int id) {
		this.id = id;
	}
	public double getBalance() {
		return balance;
	}
	public void setBalance(double balance) {
		this.balance = balance;
	}
	public String getCurrency() {
		return currency;
	}
	public void setCurrency(String currency) {
		this.currency = currency;
	}
	public String getStatus() {
		return status;
	}
	public void setStatus(String status) {
		this.status = status;
	}
}
