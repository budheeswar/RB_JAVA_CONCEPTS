package com.collections;

import java.util.HashSet;
import java.util.SortedSet;
import java.util.TreeSet;

public class TreeSetExample {

	public static void main(String[] args) {
		// HASHSET -- dont allow duplicates ,  dont follow insertion order
		HashSet<String> s1= new HashSet<>();
		s1.add("DOG");
		s1.add("ZEBRA");
		s1.add("CAT");
		s1.add(null);
		System.out.println(s1);
		HashSet<String> NotNullValues = new HashSet<>();
		for(String s:s1) {
			if(!(s == null)) {
				NotNullValues.add(s);
			}
		}
		System.out.println(NotNullValues);
		
		// TreeSet -- No duplicates , Sorted order , No null elemts can be added
		TreeSet<String> s2 = new TreeSet<>();
		s2.add("DOG");
		s2.add("ZEBRA");
		s2.add("CAT");
		s2.add("ANT");
		//s2.add(null);
		System.out.println(s2);
		
		// Sorted set is similar to tree set but it is interface. can be created using treeset only
		SortedSet<String> s3 = new TreeSet<>();
		s3.add("DOG");
		s3.add("ZEBRA");
		s3.add("CAT");
		s3.add("ANT");
		System.out.println(s3);
	}

}
