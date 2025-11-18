package com.singleton;

public class Singleton {
	// A Singleton class is a class the allows only one Object/Instance to b created for the entire Application.
	// used when one central object shared everywhere ext  DriverManager. ConfigLoader
	// Key RUles -- Private Constructor[prevents object creation], Private Static Instance[stores single object] , Public static method [ return object]

	private static Singleton instance;  // instance == object

	private Singleton() {
		// restricting anyone to create object
	}

	public static Singleton getInstance() {
		if (instance == null) {
			instance = new Singleton();

		}
		return instance;
	}
	
	public void getDriver() {
		System.out.println("Driver Started");
	}
}
