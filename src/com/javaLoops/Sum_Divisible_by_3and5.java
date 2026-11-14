package com.javaLoops;

import java.util.Scanner;

public class Sum_Divisible_by_3and5 {

	public static void main(String[] args) {
		Scanner s=new Scanner(System.in);
		System.out.println("enter n:");
		int n=s.nextInt();
		int sum=0;
		for(int i=1;i<=n;i++) {
			sum+=i;
			if(sum%3==0 && sum%5==0) {
				System.out.print(sum+ "  ");
			}
			
		}

	}

}
