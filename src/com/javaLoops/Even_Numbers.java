package com.javaLoops;

import java.util.Scanner;

public class Even_Numbers {

	public static void main(String[] args) {
		Scanner s=new Scanner(System.in);
		System.out.println("enter a number");
		int n=s.nextInt();
		for(int i=2;i<=n;i=i+2) {
			System.out.println(i);
			
		}

	}

}
