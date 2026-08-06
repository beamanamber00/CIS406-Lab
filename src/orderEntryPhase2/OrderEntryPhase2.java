// Amber Beaman CIS406 OrderEntryPhase2

package orderEntryPhase2;

import java.util.Scanner;

public class OrderEntryPhase2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Scanner input = new 
Scanner(System.in);

        // Variables
        String itemNumber;
        String itemDescription;
        double itemPrice;
        int quantity;
        double grossAmount;
        double taxPercent;
        double taxAmount;
        double discountPercent;
        double discountAmount;
        double netAmount;
                                                                        
        // Input
        System.out.print("Enter item number: ");
        itemNumber = input.nextLine();
                                                                                        
        System.out.print("Enter item description: ");
        itemDescription = input.nextLine();
                                                                                                        
        System.out.print("Enter item price: ");
        
        itemPrice = input.nextDouble();
         
        System.out.print("Enter quantity ordered: ");
        quantity = input.nextInt();
                         
        // Calculate gross amount
        grossAmount = itemPrice * quantity;
                                 
        System.out.print("Enter tax percentage: ");
        taxPercent = input.nextDouble();
                                                 
        // Calculate tax amount
        taxAmount = grossAmount * (taxPercent / 100);
                                                         
        System.out.print("Enter discount percentage: ");
        discountPercent = input.nextDouble();
        
        // Calculate discount amount
        discountAmount = grossAmount * (discountPercent / 100);
                
        // Calculate net amount
        netAmount = grossAmount + taxAmount - discountAmount;
                        
        // Output
        System.out.println();
        System.out.println("Item Number\tItem Description\tItem Price\tQuantity\tTax %\tTax Amount\tDiscount %\tDiscount Amount\tNet Amount");
                                                
        
System.out.printf("%s\t\t%s\t\t%.2f\t\t%d\t\t%.2f\t%.2f\t\t%.2f\t\t%.2f\t\t%.2f",                
				itemNumber,
                itemDescription,
                itemPrice,
                quantity,
                taxPercent,
                taxAmount,
                discountPercent,
                discountAmount,
                netAmount);
                                                                                                                                                                                
		input.close();
                                                                         
	}

}
