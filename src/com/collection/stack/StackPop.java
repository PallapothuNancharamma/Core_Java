package com.collection.stack;

import java.util.List;
import java.util.Stack;

public class StackPop {

	public static void main(String[] args) {
		Stack<String> stack=new Stack<>();
		stack.push("Java");
		stack.push("MySql");
		stack.push("Html");
		System.out.println(stack);
		stack.pop();
		System.out.println("After PoP "+stack);

	}

}
