package com.oops.abstraction;

public abstract class Payment {
	abstract void makePayment();
	void displayMessage() {
		System.out.println("hi this abstract Concrete method ");
	}

}
class UPIPayment extends Payment{
	@Override
	void makePayment() {
		System.out.println("this is the UPIPayment");
	}
	@Override
	void displayMessage() {
		System.out.println("hi this child Concrete method ");
	}
	
	
	
}


class CreditCardPayment extends Payment{
	@Override
	void makePayment() {
		System.out.println("this is the credit card payment");
	}
}


class NetBankingPayment extends Payment{
	@Override
	void makePayment() {
		System.out.println("this is the Net Banking Payment");
	}
}