
//1. Take an integer input and print "Positive" if the number is greater than zero. if the number is less than zero print "negative".

package com.LogicalStatements;
import java.util.Scanner;
public class Test2 {

	public static void main(String[] args) {
	Scanner sc = new Scanner(System.in);
	System.out.println("Enter a number");
	int num = sc.nextInt();
	if(num > 0) {
		System.out.println("Positive");
	}else {
		System.out.println("negative");
	}

	}

}
