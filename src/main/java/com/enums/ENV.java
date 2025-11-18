package com.enums;

public enum ENV {
	// An ENUM is an special data type in java used to define a collection of constant values.
	// works like a class but only contains constants
		
	//SUNDAY(0),MONDAY(1),TEUSDAY(2),WEDNESDAY(3),THURSDAY(4),FRIDAY(5),SATURDAY(6);
	DEV("Development"), QA("QA Environment"),PROD("PRODUCTION ENVIRONMENT");
	
	private final String value;

	ENV(String i) {
		
		this.value=i;
	}
	public String getEvnironmentName() {
		return value;
	}

}
