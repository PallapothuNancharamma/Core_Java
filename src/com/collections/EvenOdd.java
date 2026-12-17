package com.collections;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;

public class EvenOdd {

	public static void main(String[] args) {
		Collection<String> names=new ArrayList<>();
		Collection<String> names1=new ArrayList<>();
		Collection<String> namesAll=new ArrayList<>();
		int ecount=0;
		int ocount=0;
		names.add("abhi");
		names.add("sita");
		names.add("sruthi");
		names.add("sawthi");

		/*
		 * Iterator<Integer> itr=c.iterator(); while(itr.hasNext()) {
		 * if(itr.next()%2==0) { ecount++; } else { ocount++; }
		 * 
		 * }
		 */
		names1.add("abhisheak");
		names1.add("shreyas");
		names1.add("surya ");
		names1.add("sharma");
		
		namesAll.addAll(names);
		namesAll.addAll(names1);
		
		names.remove("abhi");
		System.out.println(names);
		
		namesAll.removeAll(names);
		System.out.println(namesAll);
		



		/*
		 * System.out.println("even count :"+ecount++);
		 * System.out.println("odd count :"+ocount++);
		 */

	}

}
