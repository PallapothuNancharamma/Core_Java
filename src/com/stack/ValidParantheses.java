package com.stack;

import java.util.Scanner;
import java.util.Stack;

public class ValidParantheses {

	public static void main(String[] args) {
		Stack<Character> st=new Stack<>();
		Scanner s=new Scanner(System.in);
		System.out.println("enter the paranthesis");
		String str=s.next();
		boolean valid=false;
		
		for(int i=0;i<str.length();i++) {
			if(str.length()/2==1) {
				System.out.println("odd legth");
				break;
			}
			char c=str.charAt(i);
			if(c=='{'||c=='[' || c=='(') {
				st.push(c);

			}
			else if(!st.isEmpty()) {
					if(st.peek()=='{' && c=='}') {
						st.pop();
						valid=true;

					}
					else if(st.peek()=='(' && c==')') {
						st.pop();
						valid=true;

					}
					else if(st.peek()=='[' && c==']') {
						st.pop();
						valid=true;

					}


				}
			

			}
		if(!st.isEmpty()) {
			valid=false;
		}
			System.out.println(valid);

		}

}
