package com.collection.list;

import java.util.ArrayList;
import java.util.List;

public class ArrayListSorting {
	public static void main(String[] args) {
		List<Integer> l1=new ArrayList<>();
		List<Integer> l2=new ArrayList<>();
		List<Integer> result=new ArrayList<>();
		l1.add(2);
		l1.add(4);
		l1.add(6);
		l2.add(1);
		l2.add(3);
		l2.add(5);
		result.addAll(l1);
		result.addAll(l2);
		System.out.println(result);
		for(int i=0;i<result.size()-i;i++) {
			for(int j=0;j<result.size()-1;j++) {
				if(result.get(j)>result.get(j+1)) {
					int temp=result.get(j+1);
					result.set(j+1,result.get(j));
					result.set(j,temp);
					
					
				}
			}
			
		}
		System.out.println("after sorting"+result);
		}

}
