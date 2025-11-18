package com.arrays;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.ListIterator;
import java.util.Vector;

public class LinkedListExample {

	public static void main(String[] args) {
		
		// If you want to get the values very fast go wth ArrayList or if you want to insert or delete the values very fast go with linked list
	
		
		LinkedList<String> linkedlist = new LinkedList<>();
		// get(). set(), add(). addFirst(), addLast(), contains, size, remove, forEach, isEmppty, clear , Collections.sort(), min, max
		System.out.println(linkedlist.isEmpty());
		linkedlist.add("Deva");
		System.out.println(linkedlist);
		System.out.println(linkedlist.isEmpty());
		System.out.println(linkedlist.size());
		System.out.println(linkedlist.add("Deva")); // duplicate
		System.out.println(linkedlist.set(1, "Raj"));
		linkedlist.add("Mahi");
		linkedlist.add("Gani");
		System.out.println(linkedlist);
		
//		Vector<String> v = new Vector<>();
//		v.add("Buddeeswar");
//		v.set(1, "Jash");
//		v.remove(1);
//		v.isEmpty();
		
		
		
		ArrayList<String> list = new ArrayList<>(Arrays.asList("Dora","Bujji","Cartoon","Sai"));
		System.out.println(list);
		System.out.println("printing list values using Iterator prvided by collections");
		
		
		
		
		/////
		///Iterator works for all Collections where as ListIterator works for List Collection
		///Iterator for forward and ListIterator for both forward and backward
		///List Iterator is more powerful
		Iterator<String> itr = list.iterator(); // accepts no parameter
		while(itr.hasNext()) {
			System.out.println(itr.next());
		}
		//while(itr.haspre)
		System.out.println("List ITERATOR INITIALIZING");
		ListIterator<String> linkedItr = linkedlist.listIterator(linkedlist.size()); // mandator to pass Paramater size
		while(linkedItr.hasNext()) {
			System.out.println(itr.next());
		}
		System.out.println("preivous value");
		while(linkedItr.hasPrevious()) {
			System.out.println(linkedItr.previous());
		}
		
		
		
		
		
		
		
	}

}
