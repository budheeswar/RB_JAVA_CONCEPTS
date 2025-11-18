package com.rb.constructor;

public class Bike extends Vehicle{
	
	public Bike() {
		// bike default constructor
		System.out.println("Starting BIKE");
	}
	public Bike(String bikeName) {
		super(bikeName);
		System.out.println(bikeName);
		
	}

	public static void main(String[] args) {
		//Bike bike = new Bike();
		Bike bike = new Bike("Pulsar");
		bike.getHome();
		
	
	}
	public void getHome() {
		super.gotoHome();
		System.out.println("REACHED HOME");
		this.takeRest();
	}
	public void takeRest() {
		System.out.println("TAKING REST NOW");
	}
	//STARTING "+vehicleName +" VEHICLE
	// pulsar
	// going to home
	//reaced home
	// taking res tnow

}
