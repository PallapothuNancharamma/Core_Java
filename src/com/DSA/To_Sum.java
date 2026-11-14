package com.DSA;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Scanner;

public class To_Sum {
	public static int[] tosum(int[] num,int target) {
		HashMap<Integer,Integer> map=new HashMap<>();
		for(int i=0;i<num.length;i++) {
			int difference=target-num[i];
			if(map.containsKey( difference)) {
				return new int[] {map.get( difference),num[i]};
		}
			map.put(num[i], i);
		}
		return new int[] {};
		
	}
		

	public static void main(String[] args) {
		Scanner s=new Scanner(System.in);
		System.out.println("enter n:");
		int n=s.nextInt();
		System.out.println("enter target value");
		int target=s.nextInt();
		int a[]=new int[n];
		System.out.println("enter the array values");
		for(int i=0;i<n;i++) {
			a[i]=s.nextInt();
		}
		int[] result=tosum(a,target);
		System.out.println(Arrays.toString(result));

	}

}
