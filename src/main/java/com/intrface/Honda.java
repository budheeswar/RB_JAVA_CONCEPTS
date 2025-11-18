package com.intrface;

public class Honda implements ICar{

	public static void main(String[] args) {
		Honda h = new Honda();
		h.start();

	}

	@Override
	public void start() {
		System.out.println("STARTING HONDA CAR");
		
	}
	

}
