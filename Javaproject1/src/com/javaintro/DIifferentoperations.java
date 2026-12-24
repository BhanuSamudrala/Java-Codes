package com.javaintro;

public class DIifferentoperations {
	
	int a = 300;
	int b = 200;
	
	void addition() {
		System.out.println(a+b);
		
	}
	void substraction() {
		System.out.println(a-b);
	}
	void multiplication() {
		System.out.println(a*b);
		
	}
	void division() {
		System.out.println(a/b);
	}

	public static void main(String[] args) {
		DIifferentoperations c = new DIifferentoperations();
		c.addition();
		c.substraction();
		c.multiplication();
		c.division();
	

	}

}
