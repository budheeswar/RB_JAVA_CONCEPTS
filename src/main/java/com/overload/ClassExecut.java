package com.overload;

public class ClassExecut {

	public static void main(String[] args) {
		
		OverLoadOverrideExample.print();
		OverLoadOverrideExample.print("DEVA");
		OverLoadOverrideExample.print("RAM", 2);
		OverLoadOverrideExample o = new OverLoadOverrideExample();
		o.greet();
		o.greet("SATH");

	}
	

}
