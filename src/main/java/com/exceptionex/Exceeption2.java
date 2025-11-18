package com.exceptionex;

import java.io.FileInputStream;
import java.io.FileNotFoundException;

public class Exceeption2 {

	public static void main(String[] args) throws FileNotFoundException {
		// Arithmetic exception -- Un checked Excpetion [Run time Excpetion]
		// IO Exception -- Checked Exception [ Compile time Exception]
		int x =0;
		
		// RUN TIME EXCPTION
		
		// Compile time Exception
		
		int z =10;
		// Different ways to handle Exception
		//1. By Using Try Catch block
		//2. By Using throws keyword
		
		FileInputStream fis = new FileInputStream("data.txt");
		try {
			
			int y= 10/x;
			System.out.println(y);
			Thread.sleep(10);
		}catch(Exception ex) {
			// do nothing
		}
		System.out.println("EXECUTION NOT STOPED");
		
		

	}

}
