package com.collections;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;

public class SetExamples {

	public static void main(String[] args) {
	    // HASHSET
		// dont allow duplicates
		// dont follow orders -- prnts evelemts radomly
		
		ArrayList<Integer> list = new ArrayList<>();
		list.add(10);
		list.add(20);
		list.add(30);
		list.add(10);
		System.out.println(list);
		
		HashSet<Integer> s = new HashSet<>(list);
		System.out.println(s);
		System.out.println("Maxi value="+Collections.max(s));
		
		HashSet<String> s1= new HashSet<>();
		s1.add("DOG");
		s1.add("ZEBRA");
		s1.add("CAT");
		System.out.println(s1);
		
		
		
		HashSet<Integer> set = new HashSet<>();
		set.add(60);
		set.add(20);
		set.add(30);
		//System.out.println(set);
		
		// for each
		for(Integer i : set) {
			//System.out.println("Set Value is ="+i);
		}
		//System.out.println("ITERator");
		// iterator
		Iterator itr = set.iterator();
		while(itr.hasNext()) {
			//System.out.println(itr.next());
		}
		
		
		
		

	}

}
