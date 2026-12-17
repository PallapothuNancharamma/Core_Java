package com.exceptionHandling;

import java.util.InputMismatchException;
import java.util.Scanner;

public class UnChExceptions {

	public static void main(String[] args) {
		Scanner s=new Scanner(System.in);
		String str="abhi";
		int[] arr=new int[2];
		String str1=null;
		System.out.println("enter a:");
		try {
			 int a=s.nextInt();//input miss match exception
			System.out.println(10/2);//arithmetic 
			System.out.println(str1.length());//null pointer exception
			System.out.println(str.charAt(10));//input index out of bounds
			arr[0]=1;
			arr[1]=2;
			arr[2]=3;//array index out of bounds
		}
		
		catch(ArithmeticException e) {
			System.err.println(e.getMessage());
		}
		catch(StringIndexOutOfBoundsException e) {
			System.err.println(e.getMessage());
		}
		catch(ArrayIndexOutOfBoundsException e) {
			System.err.println(e.getMessage());
		}catch(NullPointerException e) {
			System.err.println(e.getMessage());
		}
		catch(InputMismatchException e) {
			System.err.println(e.getMessage());
		}
		finally {
			System.out.println("finally");
		}

	}

}
