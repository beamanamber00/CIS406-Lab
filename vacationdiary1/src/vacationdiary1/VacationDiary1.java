//Amber Beaman CIS406 Vacation Diary 1
package vacationdiary1;

import java.util.Scanner;

public class VacationDiary1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Scanner input = new Scanner (System.in);

		System.out.println("Vacation Diary\n");

		System.out.print("Enter Date Vacation Started (mm/dd/yyyy): ");
		String date = input.nextLine();

		System.out.print("Enter City Visited: ");
		String city = input.nextLine();
	
		System.out.print("Enter Country Visited: ");
		String country = input.nextLine();
	
		System.out.print("Enter number of days: "); 
		int days = input.nextInt();
		input.nextLine(); // Clear input buffer
	
		System.out.print("Enter Mode of Travel (car, airplane, ship, train, bus): ");
		String travel = input.nextLine().toLowerCase();

		switch (travel) { 
			case "car":
			case "airplane":
			case "ship":
			case "train": 
			case "bus":
				System.out.println(" \nDetails of your Trip:");
				System.out.println("Date: " + date);
				System.out.println("City: " + city);
				System.out.println("Country: " + country);
				System.out.println("Number of Days: " + days);
				System.out.println("Traveled By: "+ travel);
				break;
				
			default:
				System.out.println(" \nInvalid mode of travel entered.");
		}
					
		System.out.println("Bye!!!");
					
		input.close();
	}
}