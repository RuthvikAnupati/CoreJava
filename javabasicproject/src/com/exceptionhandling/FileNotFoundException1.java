
package com.exceptionhandling;

import java.io.FileReader;
import java.io.FileNotFoundException;
import java.io.IOException;

public class FileNotFoundException1 {

    public static void main(String[] args) throws IOException, InterruptedException {

        System.out.println("Started");

        try {
            FileReader fr1 = new FileReader("D:/VCUBE/COREJAVA/IOExceFile3.txt");

            int i = fr1.read();

            while (i != -1) {
                System.out.print((char) i);
                i = fr1.read();
                Thread.sleep(100);
            }

            fr1.close();

        } catch (FileNotFoundException e) {
            System.out.println("File not found!");
            e.printStackTrace();
        }

        System.out.println();
        System.out.println("Ended");
    }
}
