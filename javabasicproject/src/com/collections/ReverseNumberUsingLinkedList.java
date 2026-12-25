package com.collections;

import java.util.LinkedList;

public class ReverseNumberUsingLinkedList {

	public static void main(String[] args) {

		 int num = 12345;

	        LinkedList<Integer> list = new LinkedList<>();

	        // Store digits
	        while (num > 0) {
	            list.addFirst(num % 10);
	            num = num / 10;
	        }

	        // Reverse the list manually
	        LinkedList<Integer> rev = new LinkedList<>();

	        for (int i = list.size() - 1; i >= 0; i--) {
	            rev.add(list.get(i));
	        }

	        // Print reversed number
	        for (int digit : rev) {
	            System.out.print(digit);
	        }
	}

}
