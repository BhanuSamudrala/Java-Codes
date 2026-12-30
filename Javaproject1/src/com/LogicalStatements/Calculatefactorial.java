//Given a positive integer n (e.g., n = 5), calculate its factorial (5 * 4 * 3 * 2 * 1 = 120).

package com.LogicalStatements;
import java.util.Scanner;
public class Calculatefactorial {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int n =5 ;
        int fact = 1;

        for (int i = n; i >= 1; i--) {

            fact = fact * i;
        }

        System.out.println(fact);
    }
}