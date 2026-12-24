package com.LogicalStatements;
import java.util.Scanner;
public class Test1 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter your age");
		int age = sc.nextInt();
		if(age>18) {
			System.out.println("Congrulations you are eligible for voting");
		}else {
			System.out.println("Not eligible for voting");
		}
	}

}
