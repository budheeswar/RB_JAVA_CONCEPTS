package com.collections;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class ArrayListExample {

	public static void main(String[] args) {
		
		// ArrayList is a type of List 
		// It is part of java.util package
		// Maintains Insertion order
		// Allow Duplicates
		// provies Index based access
		String[] names = {"deva","raj","prakash","meena"};
		
		// Declaration and Initialization
		ArrayList<String> list = new ArrayList<>();
		list.add("deva");
		list.add("Meena");
		list.add("Raj");
		
		list.addFirst("Mahesh");
		
		list.add("Deva"); // allows duplicates
		list.add("Deva");
		System.out.println(list);
		// Find the Count of Deva
		int count=0;
		for(String name:list) {
			if(name.equalsIgnoreCase("Deva")) {
				count++;				
			}
		}
		System.out.println("Deva count = "+count);
		
		// Remove element
		list.remove(2);
		System.out.println(list);
		System.out.println(list.size());
		for(int i=0;i<list.size();i++) {
			System.out.println(list.get(i));
		}
		 // contains method
		System.out.println(list.contains("Maheshhhhh"));
		
		System.out.println(list.isEmpty());
		list.clear();
		System.out.println(list.isEmpty());
		System.out.println(list);
		
		ArrayList<String> dummy = new ArrayList<>();
		dummy.add("Budhi");
		// 
		list.addAll(dummy);
		System.out.println(list);
		list.add("deva");
		list.add("Meena");
		list.add("Raj");
		System.out.println(list);
		list.set(2, "RAJU");
		System.out.println(list);
		list.add(1,"Second");
		System.out.println(list);
		list.remove(3);
		System.out.println(list);
		list.add("Abhi");
		System.out.println(list);
		Collections.sort(list, Collections.reverseOrder()); // descending order -- need to pass comparator i.e reverseOder
		System.out.println(list);
		// get(). set(), add(). addFirst(), addLast(), contains, size, remove, forEach, isEmppty, clear , Collections.sort(), min, max
		
		ArrayList<String> originalList = new ArrayList<>();
		originalList.add("Deva");
		originalList.add("Raj");
		originalList.add("Abhi");
		System.out.println(originalList);
		ArrayList<String> original = new ArrayList<>();
		
		ArrayList<String> sortedList = new ArrayList<>();
		Collections.sort(originalList);
		original  = originalList;
		sortedList = originalList;
		originalList = original;
		System.out.println(originalList);
		System.out.println(sortedList);
		
		ArrayList<Integer> numbers = new ArrayList<>();
		numbers.add(10);
		numbers.add(2);
		numbers.add(19);
		System.out.println(numbers);
		int maxValue = Collections.min(numbers);
		System.out.println(maxValue);
		

	}

}
