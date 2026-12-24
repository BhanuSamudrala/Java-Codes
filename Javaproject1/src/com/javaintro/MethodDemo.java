package com.javaintro;

public class MethodDemo {
	static void method1() {
		System.out.println("static method1");
	}
	static void method2() {
		System.out.println("static method2");
	}
	 void method3() {
		System.out.println("Instance method1");
	}
	 void method4() {
			System.out.println("Instance method2");
		}


	 public static void main(String[] args) {
		System.out.println("main method started");
		method1();
		method2();
		
		
		

	}

}
