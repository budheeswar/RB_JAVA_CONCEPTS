package com.returntypes;

public class Employee {
	
	String empName;
	int age;
	String gender;
	
	public String getEmpName() {
		return empName;
		
	}
	public void setEmpName(String empName) {
		this.empName = empName;
	}
	public int getAge() {
		return age;
	}
	public void setAge(int age) {
		this.age = age;
	}
	public String getGender() {
		return gender;
	}
	public void setGender(String gender) {
		this.gender = gender;
	}
	public Product getEmployeProductID() {
		Product p = new Product();
		p.setProductId(43);
		return p;
	}
	public String giveString() {
		
		String name= new String("Sathvik");
		
		return name;
		
	}
	
	
	
	
	
	

}

