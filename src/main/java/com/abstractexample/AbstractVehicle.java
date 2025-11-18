package com.abstractexample;

public abstract class AbstractVehicle {
	//1. ABstract class contains method with body and without body
	//2. Abstract supports single inheritance only
	//3. Abstract can have constructors
	//4. Abstract class cannot instantiate by itself that means Object creation not possible
	//5. to use Abstract methods we need to extend it in Another class.
	
	public AbstractVehicle() {
		System.out.println("ABSTRACT DEFAUTL CONSTRUCTOR");
	}
	public AbstractVehicle(String s) {
		System.out.println("ABS PARAM CONSTRCT");
	}
	
	public void animal() {
		System.out.println("ANIMAL");
	}
	public abstract void sound();

}
