package com.singleton;

public class Executor {

	public static void main(String[] args) {
	
		Normal n = new Normal();
		n.getNormal();
		
		Normal n1 = new Normal();
		n1.getNormal();
		
		Singleton s = Singleton.getInstance();
		s.getDriver();
		
		Singleton s1 = Singleton.getInstance();
		s1.getDriver();
		
		/*
		 *  Onject Instace
		 *   N      I1
		 *   N1     I2
		 *   
		 *   S     I1
		 *   S1    I1
		 * 
		 * 
		 * 
		 * 
		 */
		
		

	}

}
