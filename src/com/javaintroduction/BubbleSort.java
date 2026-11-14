package com.javaintroduction;
import java.util.Arrays;

public class BubbleSort {

	public static void main(String[] args) {
		int a[]= {12,41,23,16,87,99,87,34};
		for(int i=-0;i<a.length;i++) {
			for(int j=0;j<a.length-1;j++) {
				if(a[j]>a[j+1])
				{
					int temp;
					temp=a[j];
					a[j]=a[j+1];
					a[j+1]=temp;
				}
			}
		}
		System.out.println("the sorted array is: "+Arrays.toString(a));

	}

}
