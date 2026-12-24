
//Take an integer (1 to 7) and print the corresponding day name (e.g., 1 -> Monday). Handle invalid numbers in the default block
package com.LogicalStatements;
import java.util.Scanner;
public class Days {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a number 1 to 7");
		int Days = sc.nextInt();
		switch(Days) {
		case 1 -> System.out.println("Monday");
		case 2 -> System.out.println("Tuesday");
		case 3 -> System.out.println("Wednesday");
		case 4 -> System.out.println("Thursday");
		case 5 -> System.out.println("Friday");
		case 6 -> System.out.println("Saturday");
		case 7 -> System.out.println("Sunday");
		default -> System.out.println("Invalid Number");
		
		}
	}

}
