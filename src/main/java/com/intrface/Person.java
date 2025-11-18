package com.intrface;

public class Person implements IStudent{

	public static void main(String[] args) {
      Person p = new Person();
      p.personMethod();

	}
	public void personMethod() {
		System.out.println("THIS IS PERSON HERE");
	}
	@Override
	public void studentMethod() {
		System.out.println("THIS IS STUDENT METHOD IMPLEMENTED BY PERSON CLASS");
		
	}
	@Override
	public void generalMethod() {
		// TODO Auto-generated method stub
		
	}
	

}
