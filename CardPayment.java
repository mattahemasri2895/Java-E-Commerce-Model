package payment;

import java.util.Scanner;

public class CardPayment {
    public static void enterCardDetails(Scanner sc, double totalCost) {
	String cardNumber;
        while (true) {
            System.out.println("Enter 16-digit card number:");
            cardNumber = sc.next();
            if (cardNumber.length() == 16 && cardNumber.matches("\\d+")) {
                break;
            } else {
                System.out.println("Please enter a valid 16-digit card number.");
            }
        }

        System.out.println("Enter Expiry Date (MM/YY):");
        String expiryDate = sc.next();
	while(true)
	{
        System.out.println("Enter CVV (3 digits):");
        int cvv = sc.nextInt();
	if(cvv >= 100 && cvv <= 999){
		break;
	}else{
		System.out.println("Please enter a valid 3 digits cvv number");
	}
	}
        System.out.println("Card Payment Details:");
        System.out.println("Card Number: " + cardNumber);
        System.out.println("Expiry Date: " + expiryDate);
        System.out.println("Total Amount: " + totalCost);
        System.out.println("Payment successful using card.");
    }
}