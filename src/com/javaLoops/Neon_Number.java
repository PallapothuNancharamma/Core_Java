package com.javaLoops;

import java.util.Scanner;

public class Neon_Number {

	public static void main(String[] args) {
		Scanner s=new Scanner(System.in);
		System.out.println("enter a number:");
		int n=s.nextInt();
		int pow;
		pow=n*n;
		int rem;
		rem=0;
		int sum=0;
		int temp;
		temp=n;
		while(pow>0) {
			rem=pow%10;
			sum=sum+rem;
			pow=pow/10;
		}
		System.out.println(sum);
		if(temp==sum) {
			System.out.println("the given number is an NEON number");
		}
		else {
			System.out.println("the given number is not  an NEON number");
		}

	}

}
