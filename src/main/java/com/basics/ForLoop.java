package com.basics;

public class ForLoop {

	public static void main(String[] args) {
		
		for(int i=0;i<=5;i++) {
			System.out.print(i+" ");
			for (int k=0;k<=3;k++) {
				System.out.print(k+" ");
				
			}
			System.out.println();
		}

	}
	/*
	 *  case i = 0;   0 0 1 2 3
	 *  case i=1      1 0 1 2 3
	 *  case i =2     2 0 1 2 3
	 *                3
	 * 
	 * 
	 * 
	 */

}
