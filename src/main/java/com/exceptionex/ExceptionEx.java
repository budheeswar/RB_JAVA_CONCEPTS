package com.exceptionex;

import java.io.FileInputStream;

public class ExceptionEx {

	public static void main(String[] args)  {
		// An Excpetion is an Unexpected event the disrupts the normal flow of the program
		// File not found example, 
		// divide by zero
		
		/*
		 * Throwable [Class]
		 *         --Exception [we can handle]
		 *                  -- Checked Exception -- compile time exception [] 
		 *                  -- UnChecked Exception -- run time exception [null pointer exception]
		 *          --Error [cant handle]
		 * 
		 * Exception ---> Arithmetic Exception, IO Exce[tion, NullPointerException
		 * 
		 */
//		int x =10;
//		Thread.sleep(5);
//		FileInputStream file1 = new FileInputStream("data.txt");
		// Normal Try Catch
		try {
			
			
		}catch(Exception ex) {
			System.out.println(ex.getLocalizedMessage());
			System.out.println(ex.getCause());
			System.out.println(ex.getMessage());
		}
		
		// Multi Catch --Always add Exception in the last
		try {
			// ArithMetic Exception
//			int y = x/0;
//			System.out.println(x);
			
			// Null pointer Exception
//			TryEx e=null;
//			e.print();
			
			// File IO Exception
			FileInputStream file = new FileInputStream("data.txt");
			
			
//		}
//		catch(NullPointerException ex) {
//			System.out.println("NULL POINTER EXCEPTION");
		}catch(ArithmeticException ex) {
			System.out.println("ARITHMETIC EXCPETIONN");
		}catch(Exception ex) {
			System.out.println("GENERIC EXCEPTION");
			System.out.println(ex.getLocalizedMessage());
			System.out.println(ex.getStackTrace());
			ex.printStackTrace();
		}
		// finally block
		
		
		
		
		// unchecked exception 

	}

}
