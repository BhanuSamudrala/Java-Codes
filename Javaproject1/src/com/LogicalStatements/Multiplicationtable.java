
//1. Given an integer n (e.g., n = 5), print its multiplication table up to 10 (e.g., 5 x 1 = 5).

package com.LogicalStatements;
import java.util.Scanner;
public class Multiplicationtable {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int n = sc.nextInt();		
		int sum=0;
		
		
		for(int i = 1; i<=10; i++) {
			 sum = n * i;
			System.out.println("tables:" +sum);
		}

	}

}
