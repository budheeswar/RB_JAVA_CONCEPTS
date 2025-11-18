package com.returntypes;

public class ReturnTypesExample {
	
	public static int CURRENT_Year = 2025;
	
	// Return types
	// Returns types are nothing but what type of Date a method or function will return back to the calling function

	public static void main(String[] args) {
		//ReturnTypesExample object = new ReturnTypesExample();
//		ReturnTypesExample.printHello();
//		ReturnTypesExample.getNumber();
//		int year = ReturnTypesExample.CURRENT_Year;
//		System.out.println(year);
		//int sum=object.getNumber();
		//System.out.println(sum);
		//String name = object.getName(sum);
		//System.out.println(name);
		
		//Employee emp = ReturnTypesExample.getEmployee();
		//System.out.println(emp.getEmpName());
		Employee emp = new Employee();
		emp.setAge(20);
		emp.setEmpName("Buddeeswar");
		emp.setGender("MALE");
//		
//		String name = emp.getEmpName();
//		System.out.println(name);
//		int age = emp.getAge();
//		System.out.println(age);
//		
		Product employeeProduct =emp.getEmployeProductID();
		System.out.println("PRODUCT DETAILS "+employeeProduct.getProductID());
		Product p = new Product();
		p.createProduct("CHIPS", "50");
		
		
		Product pro =p.deleteProduct(20);
		System.out.println("THE DELETED PRODUCT ID IS "+pro.getProductID());
	
	} // Return String -- List<String> -- Set<List<String>> -- HashMap<String,List<String>>
	public static void printHello() { // vslid method names -- HellowWorld -- Hellowworld -- helloWorldNewJoinee
		System.out.println("Hellow");
	}
	public static int getNumber() {
		int a =10;
		int b= 20;
		return a+b;
	}
	public String getName(int i) {
		return "Raj";
	}
	public static Employee getEmployee() {
		Employee emp = new Employee();
		emp.setEmpName("Devaraj");
		emp.setAge(26);
		emp.setGender("Male");
		
		return emp;
		
		
		
		
	}
	

}
