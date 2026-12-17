package com.exceptionHandling;

import java.util.Scanner;

 class InvalidAmountException extends Exception{
	 
 }
 class  InvalidReasonException extends InvalidAmountException {}
 class InvalidIdException extends InvalidAmountException {
 }
 
 
	public class Portal{

	public static void main(String[] args) {
		Scanner s=new Scanner(System.in);		
		
		System.out.println("enter patient id");
		int  id=s.nextInt();
		try {
			if(id<0) {
				throw new InvalidIdException();
				
			}
			
		}
		catch(InvalidIdException e) {
			System.err.println("the in valid patient id");
			
		}
		try {
			System.out.println("enter the reason");
			String reason=s.next();
			if(reason!=null || reason.charAt(0)==1 ) {
				throw new InvalidReasonException();
				
			}
			
		}
		catch(InvalidReasonException e1) {
			
			System.err.println("invalid reason " );			
			
		}
		try {
			System.out.println("enter the amount:");
			int amount=s.nextInt();
			if(amount<=0) {
				throw new InvalidAmountException();
			}
		}
		catch(InvalidAmountException e ) {
			System.err.println("invalid amount");
		}
		
		

	}
	}


