package com.overload;

public class OverLoadOverrideExample implements MethodOverride{

	public static void main(String[] args) {
		//System.out.println("HI");
		//OverLoadOverrideExample obj = new OverLoadOverrideExample();
		//OverLoadOverrideExample.print();
//		OverLoadOverrideExample.print("DEVA");
//		OverLoadOverrideExample.print("DEVA",3);
//		OverLoadOverrideExample.print("DEVA","HARI");
		String message = OverLoadOverrideExample.print(10);
		System.out.println(message);
		

	}
	// IF a method has same name and different return type or number of parameters then it is method overload.
	public static void print() {
		System.out.println("HELLOW FROM CLASS");
	}
	public static final void print(String s) {
		System.out.println(s);
	}
	public static String print(int i) {
		System.out.println(i);
		return "MESSAGE DELIVERED";
	}
	public static void print(String s,String s2) {
		System.out.println(s);
		//
	}
	public static void print(String s,int s2) {
		System.out.println(s);
	}
	@Override
	public void greet() {
		System.out.println("THIS IS INTERFACE METHOD");
		
	}
	@Override
	public String greet(String s) {
		// some logic
		System.out.println("HELLOW");
		return null;
	}
	

}
