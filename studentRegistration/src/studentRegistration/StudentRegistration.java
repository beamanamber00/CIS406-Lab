//Amber Beaman CIS406 Student Registration Lab//
package studentRegistration;

import java.util.Scanner;

public class StudentRegistration {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Scanner input = new Scanner(System.in);
		
		// Variables
		String firstName;
		String lastName;
		int birthYear;
		String fullName;
		String password;
		
		// Title
		System.out.println("Student Registration Form");
		System.out.println();
		
		// User input
		System.out.print("Enter first name: " );
		firstName = input.nextLine();
		
		System.out.print("Enter last name: ");
		lastName = input.nextLine();
		
		System.out.print("Enter year of birth: ");
		birthYear = input.nextInt();
		
		// Concatenate first and last name
		fullName = firstName + " " + lastName;
		
		// Create Temporary password
		password = firstName + "*" + birthYear;
		
		// Display results
		System.out.println();
		System.out.println("Welcome " + fullName + "!");
		System.out.println("Your registration is complete.");
		System.out.println("Your temporary password is: " + password);
		
		input.close();
	}

}
