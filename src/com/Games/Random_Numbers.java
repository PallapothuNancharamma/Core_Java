package com.Games;

import java.util.Random;
import java.util.Scanner;

public class Random_Numbers {

	public static void main(String[] args) {
		Scanner s=new Scanner(System.in);
		Random r=new Random();
		int n=r.nextInt(100)+1;
		System.out.println("you have 3 chances to guess the number");
		for(int i=1;i<=3;i++)
		{
			System.out.println("enter the guess number");
			int guess=s.nextInt();
			if(n==guess) {
				System.out.println("congratulations u are guess the number correctly "+guess);
			}
			else if(n>guess) {
				System.out.println("ur guess number is very low ,pls guess large number");
			}
			else{
				System.out.println("ur guess number is very high ,pls guess small number");
			}
			if(i==3) {
				System.out.println("Game over \n the correct number is  "+n);
			}


		}



	}

}
