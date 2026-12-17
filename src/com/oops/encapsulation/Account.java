package com.oops.encapsulation;

public class Account {
	private long accountNumber;
	private double balance;
	private String name;
	Account(){
		
	}
	
	
	public Account(long accountNumber, double balance, String name) {
		super();
		this.accountNumber = accountNumber;
		this.balance = balance;
		this.name = name;
	}
	public void setAccountNumber(long accountNumber) {
		this.accountNumber=accountNumber;
	}
	public double getAccountNumber() {
		return accountNumber;
	}
	public void setBalance(double balance) {
		this.balance=balance;
	}
	public double getBalance() {
		return balance;
	}
	public void setName(String name) {
		this.name=name;
	}
	public String getName() {
		return name;
	}

}
