package com.pack.finalkey;

public class FinalKeyword {
	
	// IF a Variable is FInal then the Value can not be modified and its constant for entire project.
	// If a Method is FInal then we cant overload or override the final method.
	// If a Class is Final then we can not perform inheritance using extends keyword. no one can extend that final class.
	
	// Difference between Static and Final keyword.
	//1. final can b used for variables, methods and classes where as Static keywrod can only be used
	// for Variables and MEthods but not for classes
	//2. Final keyword requires object to access properties where as Static keyword not required object to access methods and variables.
	
	public  static final int YEAR = 2025;

	public static void main(String[] args) {
	
		FinalKeyword f= new FinalKeyword();
		f.executeMeth();

	}
	public  final void executeMeth() {
		System.out.println(FinalKeyword.YEAR);
		//YEAR = 2026;
		//System.out.println(FinalKeyword.YEAR);
	}
	
	

}
