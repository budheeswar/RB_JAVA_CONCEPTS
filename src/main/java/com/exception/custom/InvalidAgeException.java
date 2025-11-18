package com.exception.custom;

public class InvalidAgeException extends Exception{
	
	// How to Create Custom Exception
	/*
	 * 1.Create a Class
	 * 2.Extend Exception
	 * 3. Create a Custructor and pass the super message
	 * 
	 * 
	 */
	public InvalidAgeException(String message) {
		super(message);
	}
	public InvalidAgeException() {
		super("NOT ELIGIBLE");
	}
	
	
	


}
