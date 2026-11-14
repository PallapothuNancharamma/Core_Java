package com.javaintroduction;

public class ArraySearch {

	public static void main(String[] args) {
		int target=20;
		int a[]= {23,45,67,89,50,12,20,67,89,95};
		for(int i=0;i<a.length;i++)
		{
			if(a[i]==target) {
				System.out.println("search element "+a[i]+"  at the index " +i);
			}
			else {
				System.out.println("target element not in the array list");
			}
		}

	}

}
