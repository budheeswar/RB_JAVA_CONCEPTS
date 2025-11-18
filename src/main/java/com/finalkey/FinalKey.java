package com.finalkey;

public class FinalKey extends Benz{
	
	String name1="BUDDEESWAR";
	final String name2= "SATHVIK";
	// if a variable is final the you cannot change the variable value. it is same throughout the code

	public static void main(String[] args) {
		FinalKey k = new FinalKey();
		//k.changeName();
		k.startBenz1();

	}
	public void changeName() {
		System.out.println(name1);
		this.name1="ROOPA";
		System.out.println(name1);
		
		System.out.println(name2);
		//this.name2="LAVANYA";
		System.out.println(name1);
	}
	//@Override
	public void startBenz1() {
		System.out.println("IT IS FROM FINALKEY CLASS");
	}
	// if a method is final then you cannot override it. 
//	public void startBenz2() {
//		System.out.println("HDSD");
//	}
	

}
