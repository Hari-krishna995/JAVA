package com.jvm;

public class TestDemo4 {

// static method
	static void hello() {
		System.out.println("Hello Good Morning");
	}
	

// static main method
// JVM call the main method to execute
	public static void main(String[] args) {

		System.out.println("main method started");
		System.out.println(Thread.currentThread());

// creating object for instance method
		TestDemo4 t = new TestDemo4();

// calling static method
// we can call static method directly
		hello();

// calling instance method
// we cannot call instance method directly so we should create object for calling instance method
		t.welcome();

		System.out.println("main method ended");

	}
	
// instance method
	void welcome() {
		System.out.println("Welcome to Java");
	}

}
