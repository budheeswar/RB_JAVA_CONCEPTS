package com.string;

public class StringExample {

	public static void main(String[] args) {
		//String is a Non Primitive Data type
		// It is a class from java.lang package
		// It is used to store sequence of characters like word or sentences
		
	  // Ways to create String
	//1. By Using Literals
//		String s = "DEVA";
//		int a =10;
//		System.out.println(s);
//		//2. By using new Keywrod
//		String obj = new String("DEVA2.0");
//		System.out.println(obj);
		
		// String is IMMUTABLE --> means once the string is created then the value cannot be changed
		
		String s1 = "DEVA";
		System.out.println(s1);
		String s2=s1;
		System.out.println(s2);
		s1 = s1.concat(" RAJ");
		System.out.println(s1);
		System.out.println(s2);
		
		
		

	}

}
