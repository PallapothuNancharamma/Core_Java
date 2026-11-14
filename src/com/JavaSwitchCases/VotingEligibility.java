package com.JavaSwitchCases;

import java.util.Scanner;

public class VotingEligibility {

	public static void main(String[] args) {
		int age;
		boolean voter_id;
		boolean citizenship;
		Scanner s=new Scanner(System.in);
		System.out.println("enter the voter age:");
		age=s.nextInt();
		System.out.println("the person having votter id:");
		voter_id=s.nextBoolean();
		System.out.println("enter the citizenship :");
		citizenship=s.nextBoolean();
		if(citizenship) {
			if(age<0) {
				System.out.println("invalid age");
			}
			else if(age<18) {
				System.out.println("Not eligible for vote");
			}
			else if(age>18) {
				if(voter_id ) {
					System.out.println("eligible for vote");
				}
				else {
					System.out.println("votter id is required");
				}
			}
		else {
			System.out.println("you have to an Indiancitizen to vote");
			
		}
				

	}

	}
}
