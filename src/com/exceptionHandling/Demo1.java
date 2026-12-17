package com.exceptionHandling;

import java.util.Scanner;

public class Demo1 {
	int a=10;


	public static void main(String[] args) {
		Scanner s=new Scanner(System.in);
		Demo1 o=new Demo1();
		o=null;
		try {
			o.a=20;
			System.out.println("try");
			System.out.println(o.a);
		}
		catch(NullPointerException e) {
			System.out.println("in catch");
		}

	}

}
