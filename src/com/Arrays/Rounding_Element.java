package com.Arrays;

import java.util.Arrays;

public class Rounding_Element {

	public static void main(String[] args) {
		int[]a= {99,95,71,84,81,75,60};
		int rem=0;
		int n=0;
		int var=0;
		for(int i=0;i<a.length;i++) {
			rem=a[i]%10;
			
			if(rem<=5) {
				a[i]=a[i]-rem;
			}
			else {
				var=10-rem;
				a[i]=a[i]+var;
			}
		}
		System.out.println("rounding elements are:"+Arrays.toString(a));

	}

}
