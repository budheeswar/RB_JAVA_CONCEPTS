package com.exception.custom;

public class ExceptionExecutor {

	public static void main(String[] args) throws InvalidAgeException {
		int age = 1;
		// Difference Between Throw and Throws keyword
		// Throw is used to manually invoke an Exception
		// Throws is used in Method Level to tell the caller that this method may throw an Exception
		if(age >=18) {
			System.out.println("APPLICABLE FOR VOTING");
		}else {
			//throw new InvalidAgeException("AGE "+age+" IS NOT ELIGIBLE FOR VOTING");
			throw new InvalidAgeException();
		}

	}

}
