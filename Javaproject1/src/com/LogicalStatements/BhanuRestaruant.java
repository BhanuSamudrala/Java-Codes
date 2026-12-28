package com.LogicalStatements;
import java.util.Scanner;
public class BhanuRestaruant {
	
	//// WA POC Related to Restaurant Management using switch cases
	

	    public static void main(String[] args) {

	        System.out.println("main method started ");
	        System.out.println("Welcome to Bhanu Restaurant !!");

	        Scanner sc = new Scanner(System.in);

	        String yn = "";
	        double total_bill = 0;

	        do {
	            System.out.println("Enter a category (veg / non-veg): ");
	            String catg = sc.next();

	            switch (catg) {

	            case "veg" -> {

	                String vyn = "";
	                double vegTotalBill = 0;

	                do {
	                    System.out.println("Enter a veg Item : ");
	                    System.out.println("Enter vb for Veg Biryani");
	                    System.out.println("Enter pb for Paneer Biryani");
	                    System.out.println("Enter mb for Mushroom Biryani");
	                    System.out.println("Enter cb for Cashew Biryani");
	                    System.out.println("Enter gb for Gobi Biryani");
	                    System.out.println("Enter sb for Special Veg Biryani");
	                    System.out.println("Enter pbm for Paneer Butter Masala Biryani");
	                    System.out.println("Enter vb for Veg Biryani");

	                    String item = sc.next();

	                    switch (item) {

	                    case "vb" -> {
	                        double vbprice = 500.00;
	                        System.out.println("Veg Biriyani : " + vbprice);

	                        System.out.println("Enter quantity : ");
	                        int qty = sc.nextInt();

	                        double itemTotal = vbprice * qty;
	                        System.out.println("Total Price : " + itemTotal);

	                        vegTotalBill = vegTotalBill + itemTotal;
	                    }

	                    case "pb" -> {
	                        double pbPrice = 600.00;
	                        System.out.println("Paneer Biriyani : " + pbPrice);

	                        System.out.println("Enter quantity : ");
	                        int qty = sc.nextInt();

	                        double itemTotal = pbPrice * qty;
	                        System.out.println("Total Price : " + itemTotal);

	                        vegTotalBill = vegTotalBill + itemTotal;
	                    }

	                    case "mb" -> {
	                        double mbPrice = 450.00;
	                        System.out.println("Mushroom Biriyani : " + mbPrice);

	                        System.out.println("Enter quantity : ");
	                        int qty = sc.nextInt();

	                        double itemTotal = mbPrice * qty;
	                        System.out.println("Total Price : " + itemTotal);

	                        vegTotalBill = vegTotalBill + itemTotal;
	                    }

	                    case "cb" -> {
	                        double cbPrice = 350.00;
	                        System.out.println("Cashew Biriyani : " + cbPrice);

	                        System.out.println("Enter quantity : ");
	                        int qty = sc.nextInt();

	                        double itemTotal = cbPrice * qty;
	                        System.out.println("Total Price : " + itemTotal);

	                        vegTotalBill = vegTotalBill + itemTotal;
	                    }

	                    case "sb" -> {
	                        double sbPrice = 400.00;
	                        System.out.println("Special Veg Biriyani : " + sbPrice);

	                        System.out.println("Enter quantity : ");
	                        int qty = sc.nextInt();

	                        double itemTotal = sbPrice * qty;
	                        System.out.println("Total Price : " + itemTotal);

	                        vegTotalBill = vegTotalBill + itemTotal;
	                    }

	                    case "gb" -> {
	                        double gbPrice = 300.00;
	                        System.out.println("Gobi Biriyani : " + gbPrice);

	                        System.out.println("Enter quantity : ");
	                        int qty = sc.nextInt();

	                        double itemTotal = gbPrice * qty;
	                        System.out.println("Total Price : " + itemTotal);

	                        vegTotalBill = vegTotalBill + itemTotal;
	                    }

	                    case "pbm" -> {
	                        double pbmPrice = 550.00;
	                        System.out.println("Paneer Butter Masala Biriyani : " + pbmPrice);

	                        System.out.println("Enter quantity : ");
	                        int qty = sc.nextInt();

	                        double itemTotal = pbmPrice * qty;
	                        System.out.println("Total Price : " + itemTotal);

	                        vegTotalBill = vegTotalBill + itemTotal;
	                    }

	                    default -> System.out.println("Entered item is not available !!");

	                    }

	                    System.out.println("Do you want to continue with Veg Items? Click Y for Yes N for No");
	                    vyn = sc.next();

	                } while (vyn.equalsIgnoreCase("y"));

	                System.out.println("Total Veg Price : " + vegTotalBill);
	                total_bill = total_bill + vegTotalBill;

	                System.out.println("**********************************************");

	                System.out.println("Do you want to continue with another category? Click Y for Yes N for No");
	                yn = sc.next();
	            }

	            case "non-veg" -> {

	                String nvyn = "";
	                double non_vegTotalBill = 0;

	                do {
	                    System.out.println("Enter a Non-veg Item : ");
	                    String item = sc.next();

	                    switch (item) {

	                    case "chb" -> {
	                        double chbBiriyaniPrice = 700.00;
	                        System.out.println("Chicken Biriyani : " + chbBiriyaniPrice);

	                        System.out.println("Enter quantity : ");
	                        int qty = sc.nextInt();

	                        double itemTotal = chbBiriyaniPrice * qty;
	                        System.out.println("Total Price : " + itemTotal);

	                        non_vegTotalBill = non_vegTotalBill + itemTotal;
	                    }

	                    case "mb" -> {
	                        double mbBiriyaniPrice = 650.00;
	                        System.out.println("Mutton Biriyani : " + mbBiriyaniPrice);

	                        System.out.println("Enter quantity : ");
	                        int qty = sc.nextInt();

	                        double itemTotal = mbBiriyaniPrice * qty;
	                        System.out.println("Total Price : " + itemTotal);

	                        non_vegTotalBill = non_vegTotalBill + itemTotal;
	                    }

	                    case "fb" -> {
	                        double fbBiriyaniPrice = 500.00;
	                        System.out.println("Fish Biriyani : " + fbBiriyaniPrice);

	                        System.out.println("Enter quantity : ");
	                        int qty = sc.nextInt();

	                        double itemTotal = fbBiriyaniPrice * qty;
	                        System.out.println("Total Price : " + itemTotal);

	                        non_vegTotalBill = non_vegTotalBill + itemTotal;
	                    }

	                    case "pwb" -> {
	                        double pwbBiriyaniPrice = 550.00;
	                        System.out.println("Prawns Biriyani : " + pwbBiriyaniPrice);

	                        System.out.println("Enter quantity : ");
	                        int qty = sc.nextInt();

	                        double itemTotal = pwbBiriyaniPrice * qty;
	                        System.out.println("Total Price : " + itemTotal);

	                        non_vegTotalBill = non_vegTotalBill + itemTotal;
	                    }

	                    case "egb" -> {
	                        double egbBiriyaniPrice = 300.00;
	                        System.out.println("Egg Biriyani : " + egbBiriyaniPrice);

	                        System.out.println("Enter quantity : ");
	                        int qty = sc.nextInt();

	                        double itemTotal = egbBiriyaniPrice * qty;
	                        System.out.println("Total Price : " + itemTotal);

	                        non_vegTotalBill = non_vegTotalBill + itemTotal;
	                    }

	                    case "tcb" -> {
	                        double tcbBiriyaniPrice = 600.00;
	                        System.out.println("Tandoori Chicken Biriyani : " + tcbBiriyaniPrice);

	                        System.out.println("Enter quantity : ");
	                        int qty = sc.nextInt();

	                        double itemTotal = tcbBiriyaniPrice * qty;
	                        System.out.println("Total Price : " + itemTotal);

	                        non_vegTotalBill = non_vegTotalBill + itemTotal;
	                    }

	                    default -> System.out.println("Entered Non-veg item is not available : ");

	                    }

	                    System.out.println("Do you want to continue with Non-veg Items? Click Y for Yes N for No");
	                    nvyn = sc.next();

	                } while (nvyn.equalsIgnoreCase("y"));

	                System.out.println("Total Non veg Bill : " + non_vegTotalBill);

	                System.out.println("**********************************************");

	                total_bill = total_bill + non_vegTotalBill;

	                System.out.println("Do you want to continue with another category? Click Y for Yes N for No");
	                yn = sc.next();
	            }

	            default -> System.out.println("Entered category is not available !!");

	            }

	        } while (yn.equalsIgnoreCase("y"));

	        System.out.println("==================================");
	        System.out.println("Your Total Bill is : " + total_bill);
	        System.out.println("Thank you for visiting Vcube Restaurant !!");

	        sc.close();
	    }
	}
