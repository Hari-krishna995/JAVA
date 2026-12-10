package com.jvm;

public class TestDemo5 {

// in stack area we cannot call instance method directly
// so we should create object to call instance method
// creating of one object we can call n number of methods	

	static void method1() {
		TestDemo5 t = new TestDemo5();
		t.method2();
		t.method4();
		method3();
		System.out.println("method 1 called");
	}

// in instance method we can call static & instance method directly 
	void method2() {
		method3();
		method4();
		System.out.println("method 2 called");
	}

	static void method3() {
		System.out.println("method 3 called");
	}

	void method4() {
		System.out.println("method 4 called");
	}

	public static void main(String[] args) {
		System.out.println("main method started");
		method1();
		System.out.println("main method ended");

	}

}
