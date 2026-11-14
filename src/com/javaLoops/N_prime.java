package com.javaLoops;

import java.util.Scanner;

public class N_prime {
	static boolean isPrime(int n) {
		boolean flag=true;
		if(n==0||n==1) {
			return false;
		}
		for(int i=2;i<=n/2;i++) {
			if(n%2==0) {
				flag=false;
				break;
			}

		}
		return flag;
	}

	public static void main(String[] args) {
		Scanner s=new Scanner(System.in);
		System.out.println("enter a number:");
		int n=s.nextInt();
		System.out.println("enter the which prime number do you want:");
		int num=s.nextInt();
		int count=0;
		for(int i=1;i<=n;i++) {
			if(isPrime(i)) {
				count++;
				if(num==count) {
					System.out.println("the "+num+" prime number is "+i);
				}
			}
		}


	}

}
