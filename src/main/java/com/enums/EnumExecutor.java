package com.enums;

public class EnumExecutor {

	public static void main(String[] args) {
		System.out.println(ENV.DEV);
		
		System.out.println(ENV.PROD);
		System.out.println(ENV.DEV.getEvnironmentName());

	}

}
