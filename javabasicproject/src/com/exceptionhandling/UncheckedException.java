
// Write a Java Program to Handle the Unchecked Exceptions in a Single Class

package com.exceptionhandling;

import java.util.InputMismatchException;
import java.util.Scanner;

public class UncheckedException {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);

		// Handling InputMismatchException
		try {
			try {
				System.out.println("Enter an integer value:");
				int num = sc.nextInt();
				System.out.println("Entered number: " + num);

				// Handling ArrayIndexOutOfBoundsException
				try {
					System.out.println("Enter the size of the array:");
					int a = sc.nextInt();

					int[] arr = new int[a];

					System.out.println("Accessing array element at index 5:");
					System.out.println(arr[5]);

					// Handling ArithmeticException
					try {
						System.out.println("Enter two numbers for division:");

						int num1 = sc.nextInt();
						int num2 = sc.nextInt();

						System.out.println(num1 / num2);

						// Handling StringIndexOutOfBoundsException
						try {
							System.out.println("Enter a string:");
							String str1 = sc.next();

							System.out.println("Accessing character at index 10:");
							System.out.println(str1.charAt(10));

							// Handling NullPointerException
							try {
								System.out.println("Checking NullPointerException:");

								String str = null;
								System.out.println(str.length());

							} catch (NullPointerException e) {
								System.out.println("Null Pointer Exception: " + e.getMessage());
							}

						} catch (StringIndexOutOfBoundsException e) {
							System.out.println("String Index Out Of Bounds Exception: " + e.getMessage());
						}

					} catch (ArithmeticException e) {
						System.out.println("Arithmetic Exception: " + e.getMessage());
					}

				} catch (ArrayIndexOutOfBoundsException e) {
					System.out.println("Array Index Out Of Bounds Exception: " + e.getMessage());
				}

			} catch (InputMismatchException e) {
				System.out.println("Input Mismatch Exception: " + e.toString());
			}

		} catch (Exception e) {
			System.out.println("General Exception: " + e.getMessage());
		}finally {
			System.out.println("finally.. usshhh!");
			sc.close();
		}
	}
}
