package com.linkedlist;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class LinkedListReversing {

	public static void main(String[] args) {
		List<Integer> l1=new ArrayList<>();
		int n=137;
		int rem=0;
		int result=0;
		while(n>0) {
			rem=n%10;
			l1.add(rem);
			n=n/10;
			
		}
		System.out.println(l1);
		for(int i=l1.size()-1;i>=0;i--) {
			System.out.print(l1.get(i));
		}
	}
	

}
