package com.extendskey;

public class Benz extends Car{

	public static void main(String[] args) {
		
		Benz b=new Benz();
		b.start();
		b.startBenz();
		b.getWheels();
		System.out.println(b.name);

	}
	public void startBenz() {
		System.out.println("BENZ CAR STARTED");
	}
	public static void hellow() {
		System.out.println("HELLOW");
	}
	public void exec() {
		this.startBenz();
		this.start();
		super.start();
		String s=super.name;
	}

}
