package com.collections;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;

public class Collections1 {

	public static void main(String[] args) {
		Collection<String> names=new ArrayList<>();
		Collection<String> family=new ArrayList<>();
		names.add("Abhi");
		names.add("Venkateswarao");
		names.add("Laksmi");
		names.add("Pandu");
		names.add("sita");
		family.addAll(names);
		System.out.println(names);
		/* names.clear(); clearing all the elements in the collection */
		System.out.println(family);
		System.out.println(names.contains("pandu"));
		System.out.println(names.containsAll(family));
		System.out.println(names.equals(family));
		System.out.println(names.hashCode());
		System.out.println(family.hashCode());
		System.out.println(names.isEmpty());
		for(String e:names) {
			System.out.println(e);
		}
		

	}

}
