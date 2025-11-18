package com.basics;

public class ConditionalStmts {

	public static void main(String[] args) {
//		int m=10;
//		if(m>10) {
//			System.out.println("N IS GRATER THAN 10");
//		}else if(m==10){
//			System.out.println("N IS EQUALS TO 10");
//		}
//		else {
//			System.out.println("M IS LESS THAN 10");
//		}
		int n = 10;
		// Nested IF
		if (n > 5) {
			if (n > 9) {
				System.out.println("N IS GREATER THAN BOTH 9 and 5");
			} else {
				System.out.println("N IS LESS THAN 9 BUT GREATER THAN 5");
				if (n > 7) {
					System.out.println("N IS GREATER THAN 7 and 5");
				} else {
					System.out.println("N IS LESS THAN 7 and GREATER THAN 5");
				}
			}
		} else {
			System.out.println("N IS LESS THAN 5");
		}

	}

}
