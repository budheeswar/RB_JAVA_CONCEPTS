package com.streams;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class Streams {
	
	/*
	 * A Stream is a pipeline of operations applied to Data. It Does not store data rather it process it.
	 * 
	 * 
	 */
	public static void main(String[] args) {
		Streams.filter1();
		
	}
	public static void filter1() {
		List<Integer> list = new ArrayList<>();
		list.add(2);
		list.add(11);
		list.add(18);
		list.add(18);
		list.add(4);
		list.add(4);
		list.add(13);
		
		System.out.println(list);
		for(int i:list) {
			
		}
		
		// values greater than 10 in list
		List<Integer> greaterValues = list.stream().filter(x-> x>10).collect(Collectors.toList());
		System.out.println(greaterValues);
		
		// Filter Elements, Find First Match,Transform Values, Sorting, Distinct
		List<Integer> sorted = list.stream().sorted().toList();
		System.out.println(sorted);
		
		//Distinct
		List<Integer> distinct = list.stream().distinct().sorted().toList();
		System.out.println(distinct);
		
		List<String> names = new ArrayList<>();
		names.add("RAJU");names.add("DAMU");names.add("IMAM");
		
		Boolean n = names.stream().anyMatch(name->name.contains("IM"));
		System.out.println(n);
		String name = names.stream().filter(name1->name1.startsWith("IM")).findFirst().orElse(null);
		System.out.println(name);
		
		
		
		
	}

}
