package com.exceptionex;

public class FInallyBlock {

	public static void main(String[] args) {
		
		// File path kanukunna
		// 
		try {
			// operation
			System.out.println("TRY BLOCK");
			//System.exit(0);
			int x=0;
			System.out.println(10/x);
		}
		finally{
			System.out.println("FINALLY BLOCK");
		}

	}

}
