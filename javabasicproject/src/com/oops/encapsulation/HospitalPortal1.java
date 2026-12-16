/* Write a Java Program To Create An Hospital Portal that accept patient id, reason for sickness , amountToPay
 * -If id is not given throw InvalidPatientIdException 
 * -if reason is null throw InvalidReasonException
 * -if Amount is negitive or Zero Throw InvalidAmountException
*/
package com.oops.encapsulation;

import java.util.Scanner;

class InvalidPatientIdException extends Exception {
	public InvalidPatientIdException(String s) {
		super(s);
	}
}

class InvalidReasonException extends Exception {
	public InvalidReasonException(String s) {
		super(s);
	}
}

class InvalidAmountException extends Exception {
	public InvalidAmountException(String s) {
		super(s);
	}
}

public class HospitalPortal1 {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);

		System.out.println("Welcome To ARR Group Of Hospitals");

		try {

			System.out.println("Enter 6 digits Patient ID:");
			String patientId = sc.nextLine();

			if(patientId.length()!= 6) {
				throw new InvalidPatientIdException("Patient ID must contain exactly 6 digits");
			}

			System.out.println("Your ID is correct!");

			System.out.println("Enter your Reason:");
			String reason = sc.nextLine();

			if (reason.trim().isEmpty()) {
				throw new InvalidReasonException("Please mention reason for your visit");
			}

			System.out.println("Reason is noted!");

			System.out.println("Enter amount:");
			int amount = sc.nextInt();

			if (amount < 1000) {
				throw new InvalidAmountException("Amount must be greater than 1000 , As It is Basic Consultation Fees");
			}

			System.out.println("Amount is accepted!");
			System.out.println("Patient Registration Successful!");

		} catch (InvalidPatientIdException | InvalidReasonException | InvalidAmountException e) {

			System.out.println(e.getMessage());

		} finally {
			sc.close();
		}
	}
}
