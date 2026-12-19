package com.collection.list;

import java.util.Stack;

public class Demo1 {

	public static void main(String[] args) {
		Stack<Integer> ar=new Stack<>();
		ar.push(10);
		ar.add(20);
		ar.add(30);
		ar.add(40);
		System.out.println(ar.pop());
		ar.push(50);
		System.out.println(ar.peek());
		System.out.println(ar.search(20));
		
		System.out.println(ar);

	}

}
