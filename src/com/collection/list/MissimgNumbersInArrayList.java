package com.collection.list;

import java.util.ArrayList;
import java.util.List;

public class MissimgNumbersInArrayList {

	public static void main(String[] args) {
		List<Integer> li=new ArrayList<>();
		li.add(9);
		li.add(3);
		li.add(5);
		li.add(7);
		int max=0;
		int min=li.get(0);
		for(int i=0;i<li.size();i++) {
			if(li.get(i)>max) {
				max=li.get(i);
				
			}		
			if(min>li.get(i)) {
				min=li.get(i);
			}
		}
		for(int i=min+1;i<max;i++) {
			if(!li.contains(i)) {
				System.out.print(i+" ");
			}
			
		}

	}

}
