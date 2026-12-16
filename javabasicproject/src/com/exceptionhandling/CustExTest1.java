package com.exceptionhandling;

import java.util.Scanner;

public class CustExTest1 {

	public static void main(String[] args) throws CustomException1{
		Scanner sc = new Scanner(System.in);
		int age = sc.nextInt();
		
		sc.close();
		
		if(age>18) {
			System.out.println("Eligible to vote!!!");
		}else {
			throw new CustomException1("HaHaHa!! Pillodivi Raaa...");
		}
	}

}
