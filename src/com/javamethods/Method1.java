package com.javamethods;

import java.awt.datatransfer.SystemFlavorMap;
import java.util.Scanner;

public class Method1 {
	int add(int a,int b) {
		return a+b;
	}
	int add(int a,int b,int c) {
		return a+b+c;
	}
	int sub(int a,int b) {
		
		return a-b;
	}
	int mul(int a,int b) {
		
		return a*b;
	}
	float div(int a,int b) {
		
		return a/b;
	}

	public static void main(String[] args) {
		Method1 obj=new Method1();
		Scanner s=new Scanner(System.in);
		int c;
		int d;
		System.out.println("enter the values:");
		c=s.nextInt();
		d=s.nextInt();
		int e=s.nextInt();
		System.out.println("addition :"+obj.add(c,d));
		System.out.println("addition :"+obj.add(c,d,e));
		System.out.println("subtract :" +obj.sub(c,d));
		System.out.println("multiplication : "+obj.mul(c,d));
		System.out.println("division: "+obj.div(c,d));

	}

}
