package com.javaLoops;

import java.util.Scanner;

public class Factorial {
	static long fact=1;
	static long  factorial(int n) {
		if(n!=0) {
			fact=fact*n;
			n--;
			factorial(n);
		}
		return fact;
	}

	public static void main(String[] args) {
		Scanner s=new Scanner(System.in);
		System.out.println("enter n:");
		int n=s.nextInt();
		long r=factorial(n);
		System.out.println("factorial of "+n+" is: "+r);
		
		

	}

}
