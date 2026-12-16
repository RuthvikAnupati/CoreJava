package com.exceptionhandling;

import java.util.Scanner;

public class TryWithResources {

	public static void main(String[] args) throws CustomException1 {
		try (Scanner sc = new Scanner(System.in)) { // try(resources)

			int age = sc.nextInt();

			if (age > 18) {
				System.out.println("Eligible to vote!!!");
			} else {
				throw new CustomException1("HaHaHa!! Pillodivi Raaa...");
			}
		}

	}

}
