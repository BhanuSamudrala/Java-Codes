//1.Write a Java program to calculate the sum of the first N natural numbers.
package com.LogicalStatements;
import java.util.Scanner;
public class sumofthefirstnnaturalnumbers {

	public static void main(String[] args) {
		System.out.println("main method started");
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a number");
		int n = sc.nextInt();
		int sum =0;
		for (int i = 1; i <= n; i++) {
			sum = sum + i;
		}
		System.out.println("Sum of natural numbers:" + sum);

	}

}
