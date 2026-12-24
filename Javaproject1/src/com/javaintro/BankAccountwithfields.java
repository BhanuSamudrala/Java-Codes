
package com.javaintro;

public class BankAccountwithfields {

    // Static variable
    static int accountNumber = 1001;

    // Instance variables
    int accNo;
    String holderName;
    long mobileNumber;
    String ifscCode;
    double balance;

    // Static method to set two users' details
    public static void setDetails() {

        BankAccountwithfields b1 = new BankAccountwithfields();

        b1.accNo = accountNumber++;
        b1.holderName = "Bhanu";
        b1.mobileNumber = 9876543210L;
        b1.ifscCode = "SBIN0001234";
        b1.balance = 25000.50;

        BankAccountwithfields b2 = new BankAccountwithfields();

        b2.accNo = accountNumber++;
        b2.holderName = "Bhanu";
        b2.mobileNumber = 9876543211L;
        b2.ifscCode = "HDFC0001234";
        b2.balance = 50000.00;

        b1.printDetails();
        b2.printDetails();
    }

    // Instance method to print details
    public void printDetails() {

        System.out.println("Account Number: " + accNo);
        System.out.println("Holder Name: " + holderName);
        System.out.println("Mobile Number: " + mobileNumber);
        System.out.println("IFSC Code: " + ifscCode);
        System.out.println("Balance: " + balance);
        
    }

    // Main method
    public static void main(String[] args) {

        setDetails();

    }
}
