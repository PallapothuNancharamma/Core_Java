package com.javaintroduction;

public class LinearSearch {
	public static void main(String[] args) {
		int a[] = {21,43,56,78,98,42};
		int target=42;
		int index=-1;
		for(int i=0;i<a.length;i++){
			if(a[i]==target) {
				index=i;
				break;
			}
		}
		System.out.println(a.length);
		if(index!=-1) {
			System.out.println(target+" found at index "+index);
		}
		else {
			System.out.println("element not found");
		}
	}
}
