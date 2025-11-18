package com.thread;

import java.time.Duration;

public class Threads {

	public static void main(String[] args) throws InterruptedException {
		
		/*
		 * A Thread is an Independent path of execution inside a program. 
		 * Thread is usded to run background task, parallel execution, improving performance
		 * 
		 */
		
		System.out.println("HELLOW");
		Thread.sleep(Duration.ofSeconds(5));
		System.out.println("WELCOME");
		System.out.println("YOU");

	}

}
