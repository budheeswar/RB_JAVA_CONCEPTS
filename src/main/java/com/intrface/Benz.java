package com.intrface;

public class Benz implements ICar,IColor{

	public static void main(String[] args) {
		Benz b= new Benz();
		b.start();

	}

	@Override
	public void start() {
		System.out.println("STARTING BENZ CAR");
		
	}
	public void start(String name) {
		System.out.println("START");
	}

	@Override
	public void getColor() {
		System.out.println("BLACK");
		
	}

}
