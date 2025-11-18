package com.basics;

public class Patterns {

	public static void main(String[] args) {
		
		//Patterns.pattern2();
		Patterns.pattern3();

	}
	public static void pattern1() {
		/*
		 *  A B C D
		 *  E F G H
		 *  I J K L
		 * 
		 * 
		 * 
		 */
		char alphabit = 'A';
		for(int i=0;i<3;i++) {
			
			for(int k=0;k<4;k++) {
				
				System.out.print(alphabit+" ");
				alphabit++;
				
			}
			System.out.println("");
		}
	}
	public static void pattern2() {
		/* 
		 i=0  A * B * C
		 i=1  * D * E *
		 i=2  F * G * H
		 i=3  * I * J *
		  
		 */
		char alphabit = 'A';
		for(int i =0;i<4;i++) {
			
			for(int k = 0;k<5;k++) {
				// for I even values
				if(i%2 == 0) {
					if(k%2 ==0) {
						System.out.print(alphabit+" ");
				        alphabit++;
					}else {
						System.out.print("* ");
					}
				}
				// for I Odd values
				else {
					if(k%2 !=0) {
						System.out.print(alphabit+" ");
				        alphabit++;
					}else {
						System.out.print("* ");
					}
					
				}
				
			}
			System.out.println();
		}
	}
	public static void pattern3() {
		/*
		 i=1  1
		 i=2  2 3
		 i=3  4 5 6
		 i=4  7 8 9 10		 
		 
		 */
		int count = 1;
		for(int i=1;i<=4;i++) {
			
			for(int k = 1;k<=i;k++) {
				System.out.print(count+++" ");
				
			}
			System.out.println();
		}
	}
	
	

}
