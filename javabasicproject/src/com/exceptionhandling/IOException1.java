package com.exceptionhandling;

import java.io.File;
import java.io.IOException;

public class IOException1 {

	public static void main(String[] args) throws IOException {
		System.out.println("Started");

		File f1 = new File("D:/VCUBE/COREJAVA/IOExceFile2.txt");

//		try {
//			f1.createNewFile();
//		} catch (IOException e1) {
//			System.out.println(e1.getMessage());
//			e1.printStackTrace();
//		}
		
		f1.createNewFile();

		System.out.println("Ended");
	}

}
