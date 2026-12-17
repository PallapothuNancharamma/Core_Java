package com.oops.abstraction;

public class PaymentTest {

	public static void main(String[] args) {
		Payment u=new UPIPayment();
		u.makePayment();
		u.displayMessage();
		Payment c=new CreditCardPayment();
		c.makePayment();
		c.displayMessage();
		Payment n=new NetBankingPayment();
		n.makePayment();
		n.displayMessage();
		

	}

}
