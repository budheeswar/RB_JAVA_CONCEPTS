package com.statica;

public class StaticExample {

	public static void main(String[] args) {
		StaticExample.StaticMeth();
		StaticExample s = new StaticExample();
		s.NormalMeth();
		StaticExample.StaticMeth();
		

	}
	public void NormalMeth() {
		System.out.println("NORMAL METHOD");
	}
	public static void StaticMeth() {
		System.out.println("STATIC METHOD");
	}

}
