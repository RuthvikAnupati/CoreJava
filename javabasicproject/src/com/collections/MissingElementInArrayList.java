// Write a Java Program to Find the Missing numbers in a given arraylist
package com.collections;

import java.util.ArrayList;
import java.util.Collections;

public class MissingElementInArrayList {

	public static void main(String[] args) {
		ArrayList<Integer> list = new ArrayList<>();
		list.add(8);
		list.add(10);
		list.add(4);
		list.add(3);
		list.add(1);
		
		System.out.println(list);
		
		int min = Collections.min(list);
		int max = Collections.max(list);

		for (int i = min; i <= max; i++) {
			if (!list.contains(i)) {
				System.out.print(i + " ");
			}
		}
	}
}
