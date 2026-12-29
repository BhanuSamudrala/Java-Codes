//3.Write a Java program to find all factors of a given number.
package com.LogicalStatements;
import java.util.Scanner;
public class Factorsofagivennumber {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a number");
		int n = sc.nextInt();
		for(int i=1;i<=n;i++) {
			if(n%i==0) {
				System.out.println("Factors:" +i);
			}
			
		}
		
	}

}
