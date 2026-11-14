package com.oops.encapsulation;

public class Test {

	public static void main(String[] args) {
		
		Account o=new Account();
		
		Account o1=new Account(23451,220000.00,"aadhi");
		o1.getAccountNumber();
		o1.getBalance();
		o1.getName();
		o.setAccountNumber(123456L);
		o.setBalance(203426);
		o.setName("Abhi");
		System.out.println(o.getAccountNumber());
		System.out.println(o.getBalance());
		System.out.println(o.getName());

	}

}
