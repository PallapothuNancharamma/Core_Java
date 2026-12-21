package com.collection.Map;

import java.util.Map;
import java.util.Scanner;
import java.util.TreeMap;

public class FrequencyCount {

	public static void main(String[] args) {
		Scanner s=new Scanner(System.in);
		System.out.println("enter the string:");
		String str=s.next();
		//Map<Character,Integer> map=new HashMap<>();//not following insertion order and also not following sort order,allow 1 null key multiple null values
		//Map<Character,Integer> map=new LinkedHashMap<>();//Linked hashMap following insertion order , allow multiple null key, values(duplicates)
		Map<Character,Integer> map=new TreeMap<>();//following the sort order , dont allow null keys ,and allow multiple valuesin null
		//follows the red black tree(RBT)
		for(int i=0;i<str.length();i++) {
			char c=str.charAt(i);
			if(map.containsKey(c)) {
				map.put(str.charAt(i),map.get(c)+1);
				
			}
			else {
				map.put(c, 1);
			}
		}
		System.out.println(map);
	}

}
