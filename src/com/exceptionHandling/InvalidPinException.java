package com.exceptionHandling;

import java.util.Scanner;

public class InvalidPinException extends Exception{

	static Scanner s=new Scanner(System.in);
	static void  validPin(int pin) throws InvalidPinException {
		int n=1;
		while(n<=3) {
			System.out.println("enter the ATM pin");
			int p=s.nextInt();

			if(p==pin) {
				System.out.println("Successfully login");
				break;
			}

			else if(n<=3) {
				try {
					throw new InvalidPinException();
				}
			
			catch(InvalidPinException e) {
				System.out.println("invalid pin number try again");
			}
		}

			
			if(n==3){
				System.out.println("Your account is temporarily blocked");
			}
			n++;
		}


	}

	public static void main(String[] args)throws InvalidPinException {
		int pin=1234;
		
			validPin(pin);
		





	}

}
