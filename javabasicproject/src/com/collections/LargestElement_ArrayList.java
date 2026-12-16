// Find the largest element in an ArrayList.

package com.collections;

import java.util.ArrayList;

public class LargestElement_ArrayList {

	public static void main(String[] args) {
		ArrayList<Integer> num = new ArrayList<>();

		num.add(30);
		num.add(90);
		num.add(70);
		num.add(10);
		num.add(80);
		num.add(20);

		int largest = num.get(0);

		for (int i = 1; i < num.size(); i++) {
			if (num.get(i) > largest) {
				largest = num.get(i);
			}
		}
		System.out.println(largest);

	}

}
