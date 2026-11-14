package com.Arrays;

import java.util.Scanner;

public class Second_large {

	public static void main(String[] args) {
		Scanner s=new Scanner(System.in);
		System.out.println("enter array size");
        int n=s.nextInt();
        System.out.println("enter array elements ");
        int[] a=new int[n];
        for(int i=0;i<n;i++) {
        	a[i]=s.nextInt();
        }
        int max=a[0];
        int s_max=a[0];
        for(int e:a) {
        	if(e>max) {
        		s_max=max;
        		max=e;
        	
        	}
        	else if(max>e && s_max<e) {
        		s_max=e;
        	}
        }
        System.out.println("second maximum number in the given array is: "+s_max);
	}

}
