package com.javaintro;

public class Staticinstance {
		int x = 1;
		static int count=0;
		
		
	

	public static  void main(String[] args) {
		Staticinstance x = new Staticinstance();
		Staticinstance y = new Staticinstance();
		Staticinstance z = new Staticinstance();
		System.out.println(count);
		


	}
	{
		count++;  
	}
}

