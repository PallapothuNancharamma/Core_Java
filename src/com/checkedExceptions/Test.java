package com.checkedExceptions;

import java.util.Scanner;
class InvalidAgeForRegistrationException extends Exception {
	InvalidAgeForRegistrationException(String msg){
		super(msg);
	}
}
class   InvalidLisenceNumberException extends Exception{
	InvalidLisenceNumberException(String msg){
		super(msg);
	}
}

class DrivingTestNotQualifiedException extends Exception {
	DrivingTestNotQualifiedException(String msg){
		super(msg);
	}
}
class InsufficientAmountException extends Exception {
	InsufficientAmountException(String msg){
		super(msg);
	}



}

public class Test{
	public static void main(String[] args) throws Exception{
		Scanner s=new Scanner(System.in);
		System.out.println("Welcome to vechile registration!!!......");
		try {
			System.out.println("enter the age:");
			int age=s.nextInt();
			if(!isAge(age)) {
				throw new InvalidAgeForRegistrationException("This age Not eligible for vechile registration");
			}
			System.out.println("enter the lisence number");
			String lisence=s.next();
			if(!isLisence(lisence)) {
				throw new InvalidLisenceNumberException("Invalid Lisence number");
			}
			System.out.println("Are u qualified in Test?");
			System.out.println("if yes click  Yes !....");	
			System.out.println("if No click   No !.....");
			String test=s.next();
			switch(test) {
			case "no"->{
				throw new DrivingTestNotQualifiedException("not qualified in test ,Not eligible for vechile registration");

			}
			case "yes"->{
				System.out.println("u qualified the test");
			}
			}
			System.out.println("enter the amount");
			int amount=s.nextInt();
			if(amount<1500) {
				throw new InsufficientAmountException(" ur having in sufficient amount");
			}
			System.out.println("Congratulations ...... !!!!!!!!!");
			System.out.println("ur successfully registered ........");
			}
		finally {
			
		}
	}
	static boolean isAge(int age) {
		boolean status=false;;
		if(age>18 && age<70) {
			return true;
		}
		return status;

	}
	static boolean  isLisence(String lisence) {
		boolean status=true;
		if(lisence.length()<8) {
			status=false;
		}
		return status;

	}
}
