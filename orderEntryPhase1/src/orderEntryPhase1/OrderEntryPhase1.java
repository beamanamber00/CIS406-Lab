// Amber Beaman CIS406 OrderEntryPhase1
package orderEntryPhase1;

import java.util.Scanner;

public class OrderEntryPhase1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Scanner input = new Scanner(System.in);
		
		// User Input
		System.out.print("Enter item number: ");
		String itemNumber = input.nextLine();
		
		System.out.print("Enter item description: ");
		String itemDescription = input.nextLine();
		
		System.out.print("Enter item price: $");
		double itemPrice = input.nextDouble();
		
		System.out.print("Enter quantity ordered: ");
		int quantity = input.nextInt();
		
		System.out.print("Enter total tx: $");
		double tax = input.nextDouble();
		
		System.out.print("Enter total discount: $");
		double discount = input.nextDouble();
		
		// Calculate Net Amount
		double netAmount = (itemPrice * quantity) + tax - discount;
		
		// Output
		System.out.println("\nOrder Details:\n");
		
		System.out.println("Item Number\tItem Description\tItem Price\tQuantity\tTax\tDiscount\tNet Amount");
		System.out.printf("%s\t\t%s\t\t$%.2f\t\t%d\t\t$%.2f\t$%.2f\t\t$%.2f",
				itemNumber,
				itemDescription,
				itemPrice,
				quantity,
				tax,
				discount,
				netAmount);
		input.close();
	}

}
