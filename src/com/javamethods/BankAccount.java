package com.javamethods;

import java.util.Scanner;

public class BankAccount {
	static int  balance;
	void deposite(int amount) {
		balance+=amount;
	}
	void withdraw(int draw) {
		balance-=draw;
	}
	int display() {
		return balance;
	}

	public static void main(String[] args) {
		Scanner s=new Scanner(System.in);
		System.out.println("enter the balance");
		
		balance=s.nextInt();
		System.out.println("enter the deposite amount");
		int depo=s.nextInt();
		System.out.println("enter the withdraw");
		int with=s.nextInt();
		BankAccount o=new BankAccount();
		o.deposite(depo);
		o.withdraw(with);
		System.out.println("the balnce amount after with draw: "+o.display());
		

	}

}
