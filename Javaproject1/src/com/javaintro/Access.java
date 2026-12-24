package com.javaintro;

import java.util.Scanner;

public class Access {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String password = "Java123";

        System.out.println("Enter password:");
        String input = sc.nextLine();

        if (password.equals(input)) {
            System.out.println("Access Granted");
        } else {
            System.out.println("Access Denied");
        }

        sc.close();
    }
}
