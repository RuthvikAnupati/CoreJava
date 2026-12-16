package com.exceptionhandling;

import java.io.FileReader;
import java.io.IOException;

public class InterruptedException1 {

	public static void main(String[] args) throws IOException, InterruptedException {
		System.out.println("Started");

		FileReader fr1 = new FileReader("D:/VCUBE/COREJAVA/IOExceFile2.txt");
		int i = fr1.read(); // IOException

		while (i != -1) {
			System.out.print((char) i);
			i = fr1.read();
			Thread.sleep(100); // InterruptedException
		}
		System.out.println();

		System.out.println("Ended");
		fr1.close();
	}

}
