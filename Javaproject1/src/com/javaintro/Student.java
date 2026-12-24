package com.javaintro;

class Student {

    // Instance variables
    String name;
    int rollNo;
    String batch;
    long mobile;
    String collegeName;

    // Static method to set two students' details
    static void setDetails() {

        Student s1 = new Student();
        s1.name = "Bhanu";
        s1.rollNo = 101;
        s1.batch = "Batch 81";
        s1.mobile = 9059869865L;
        s1.collegeName = "ABC College";

        Student s2 = new Student();
        s2.name = "Rahul";
        s2.rollNo = 102;
        s2.batch = "Batch 81";
        s2.mobile = 9876543210L;
        s2.collegeName = "XYZ College";

        // Calling instance method
        s1.printDetails();
        s2.printDetails();
    }

    // Instance method to print student details
    void printDetails() {

        System.out.println("Student Name: " + name);
        System.out.println("Roll No: " + rollNo);
        System.out.println("Batch: " + batch);
        System.out.println("Mobile: " + mobile);
        System.out.println("College Name: " + collegeName);
        System.out.println("------------------------");
    }

    public static void main(String[] args) {

        setDetails();

    }
}
