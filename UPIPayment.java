package payment;

import java.util.Scanner;

public class UPIPayment {
    public static void enterUPIDetails(Scanner sc, double totalCost) {
        System.out.println("Enter your UPI ID (e.g., name@bank):");
        String upiId = sc.next();

        System.out.println("Enter your Bank Name:");
        String bankName = sc.next();

        System.out.println("Enter your UPI PIN (For payment confirmation):");
        int upiPin = sc.nextInt();

        System.out.println("UPI Payment Details:");
        System.out.println("UPI ID: " + upiId);
        System.out.println("Bank Name: " + bankName);
        System.out.println("Total Amount: " + totalCost);
        System.out.println("Payment successful with the entered UPI PIN.");
    }
}