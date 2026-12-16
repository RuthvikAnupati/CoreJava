package com.collections;

import java.util.ArrayList;

public class SecondLargestElement_ArrayList {

	public static void main(String[] args) {
		ArrayList<Integer> num = new ArrayList<>();

		num.add(30);
		num.add(90);
		num.add(70);
		num.add(10);
		num.add(80);
		num.add(20);

		int largest = Integer.MIN_VALUE;
		int secondLargest = Integer.MIN_VALUE;

		for (int i : num) {
			if (i > largest) {
				secondLargest = largest;
				largest = i;
			} else if (i > secondLargest && i != largest) {
				secondLargest = i;
			}
		}
		System.out.println(secondLargest);
	}

}
