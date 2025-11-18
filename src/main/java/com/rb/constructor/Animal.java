package com.rb.constructor;

public class Animal {
	
	public Animal() {
		System.out.println("ANIMAL BORNED");
	}
	public Animal(String name) {
		System.out.println(name +" IS BORNED");
	}

	public static void main(String[] args) {
		

	}
	public void getAnimalFood() {
		System.out.println("FOOD PROVIDED TO ANIMAL");
		
	}
	public void hungry() {
		System.out.println("ANIMAL IS HUNGRY");
	}
//	public void born() {
//		System.out.println("ANIMAL BORNED");
//	}
	public void killed() {
		System.out.println("ANIMAL GOT KILLED");
	}

}
