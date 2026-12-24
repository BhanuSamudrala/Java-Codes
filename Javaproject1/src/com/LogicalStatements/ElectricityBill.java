package com.LogicalStatements;

import java.util.Scanner;

public class ElectricityBill {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the units:");
        int units = sc.nextInt();

        double bill;

        if (units >= 0 && units <= 50) {
            bill = units * 0.50;
        }
        else if (units >= 51 && units <= 150) {
            bill = 50 * 0.50 + (units - 50) * 0.75;
        }
        else if (units >= 151 && units <= 250) {
            bill = 50 * 0.50 + 100 * 0.75 
                   + (units - 150) * 1.20;
        }
        else if (units > 250) {
            bill = 50 * 0.50 + 100 * 0.75 
                   + 100 * 1.20 + (units - 250) * 1.50;
        }
        else {
            System.out.println("Invalid units!!");
            sc.close();
            return;
        }

        System.out.println("Total Electricity Bill: Rs. " + bill);
        sc.close();
    }
}