package com.abstractexample;
//
public class ExecutorClass extends AbstractVehicle implements IVehicle {
	public ExecutorClass(String s) {
		super("DEVA");
		//defualt constructor
		System.out.println("DEFAULT EXECUTOR CONSTRUCTOR");
		
		
	}
	public ExecutorClass() {
		
	}

	@Override
	public void vehicleStart() {
		System.out.println("VEHICLE STARTED ");
		
	}

	@Override
	public void vehicleStop() {
		System.out.println("VEHICLE STOP");
		
	}
	public static void main(String[] args) {
		// INTERFACE
//		ExecutorClass obj = new ExecutorClass();
//		obj.vehicleStart();
//		obj.vehicleStop();
		
		//AbstractVehicle vehicle = new AbstractVehicle();
//		ExecutorClass absObj = new ExecutorClass();
//		absObj.animal(); // body present in ABstract class
//		absObj.sound(); // body not present in ABstract class
//		String s="DEVA"; 
		
		ExecutorClass ex = new ExecutorClass("hellow");
		
		
	}

	@Override
	public void sound() {
		System.out.println("SOUND");
		super.animal();
		
	}
	

}
