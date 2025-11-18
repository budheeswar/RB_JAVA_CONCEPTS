package com.arrays;

public class ArraysLecture {
	
	public static void findDuplicates() {
		//Find DUPLICATES
				String[] names = {"raj","dev","damu","bhagi","raj","dev"};
				String[] duplicates = new String[names.length];
				for(String s:names) {
					
					int i = 0;
					//String instant = s;
					int count =0;
					for(String x:names) {
						if(s == x ) {
							duplicates[i++] = s;
							count++;
						}
					}
					if(count>1) {
						System.out.print(s);
					}
				}
				System.out.println();
		
	}

	public static void main(String[] args) {
		ArraysLecture.findDuplicates();
		 // Array is a collection of similar data types
		 // Arrays used to store multiple values in single variable
		// Arrays Declaration
//		int[] numbers; // declaration
//		int number[];
//		
//		numbers = new int[5]; //memory allocation
//		
//		int[] vowels = new int[4]; // delcaration plus memory allocation
//		 
//		// initialization - way 1
//		vowels[0] = 1;
//		vowels[1] = 2;
//		
//	  // Second way of initialization
//		int[] vowel = {1,2,3,4};
//		
//		for(int x:vowel) {
//			System.out.println(x);
//		}
		
		
//		for(int i=0;i<=names.length-1;i++) {
//			System.out.println(names[i]);
//		}
		//System.out.println();
		// FOR EACH LOOP
//		for(String s:names) {
//			System.out.println(s);
//		}
		
		
		
	}
		
		
		
		

	

}
