package com.javamethods;

import java.util.Scanner;

public class LoanManagement {
	static String customerName;
	static double loanAmount;
	static float interestRate;
	static float time;

	double calculateInterest(double loanAmount, float rateOfInterest) {

		double sInterest = (loanAmount * time * rateOfInterest) / 100;

		return calculateTotalAmount(sInterest);

	}

	double calculateTotalAmount(double sInterest) {
		double totalAmount = loanAmount + sInterest;
		return calculateMonthlyEmi(sInterest, totalAmount, time);

	}

	double calculateMonthlyEmi(double sInterest, double totalAmount, float time) {
		double emi = totalAmount / (time * 12);
		return display(sInterest, totalAmount, emi);

	}

	double display(double sInterest, double totalAmount, double emi) {

		System.out.println("simple interest :" + " " + sInterest);
		System.out.println("Total amount : " + totalAmount);
		System.out.println("Emi: " + emi);
		return 0;

	}

	public static void main(String[] args) {

		Scanner s = new Scanner(System.in);
		LoanManagement o = new LoanManagement();
		System.out.println("enter the customer name: ");
		customerName = s.nextLine();
		s.nextLine();
		System.out.println("enter the loan Amount: ");
		loanAmount = s.nextInt();
		System.out.println("enter the Rate of Interest: ");
		interestRate = s.nextInt();
		System.out.println("enter the time period: ");
		time = s.nextInt();
		o.calculateInterest(loanAmount, interestRate);
		s=null;

	}

}
