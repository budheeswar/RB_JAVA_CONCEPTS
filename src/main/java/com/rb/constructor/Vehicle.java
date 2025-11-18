package com.rb.constructor;

public class Vehicle {
	//String vehicleName;
	// Constructor is a special method inside class and which will invoke upon creating object
	// constructor name should be equals to Class name
	// there is no return type
	// two types of constructos -- default constructor and parameterized constructor
	
	
	public Vehicle() {
		System.out.println("STARTING VEHICLE");
	}
	public Vehicle(String vehicleName) {
		//this.vehicleName = vehicleName;
		System.out.println("STARTING "+vehicleName +" VEHICLE");
		
	}

	public static void main(String[] args) {
//		Parent p = new Parent();
//		p.gotoHome();
		
//		Vehicle p = new Vehicle("Car");
//		p.gotoTemple();
		
		// Normal Way
//		Vehicle v= new Vehicle();
//		v.gotoTemple();
		
		
		// this is a reference variable for the current class and used to access methdos or variables inside current class
		// wont work for ststic methods
	
	}
	public void gotoTemple() {
		System.out.println("GOING TO TEMPLE");
		this.gotoHome();
	}
	public void gotoHome() {
		System.out.println("GOING TO HOME");
	}

}
