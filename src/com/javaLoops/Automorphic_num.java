package com.javaLoops;

import java.util.Scanner;

public class Automorphic_num {

	public static void main(String[] args) {
		Scanner s=new Scanner(System.in);
		System.out.println("enter n");
		int n=s.nextInt();
		int rem=0;
		int count=1;
		
		int n1=n;
		while(n>0) {
			n=n/10;
			count=count*10;
			
		}
		int sqr=n1*n1;
		System.out.println(sqr%count);
		if(sqr%count==n1) {
			System.out.println(n1+" it is a automorphic number");
			
		}
		else {
			System.out.println("it is not automorphic number");

		}
		
		
		

	}

}
