package com.exceptionhandling;

import java.util.Scanner;

public class ThrowDemo1 {

	public static void main(String[] args) {
		System.out.println("Started!!!!!");
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter Num - a : ");
		int a = sc.nextInt();

		System.out.println("Enter Num - b : ");
		int b = sc.nextInt();

		sc.close();

		if (b != 0) {
			System.out.println("Result(a/b)10 : "+a / b);
		} else {
			throw new ArithmeticException("Bruhhh dont give zero in b");
		}

		System.out.println("Ended!!!!");
	}

}
