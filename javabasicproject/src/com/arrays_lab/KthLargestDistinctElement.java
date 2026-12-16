
package com.arrays_lab;

public class KthLargestDistinctElement {

	public static void main(String[] args) {

		int[] arr = { 3, 2, 5, 5, 6, 4};
		int k = 3;

		int max = 0;
		int maxIndex = 0;

		for (int i = 0; i < k; i++) {

			max = Integer.MIN_VALUE;

			for (int j = 0; j < arr.length; j++) {

				if (arr[j] > max) {
					max = arr[j];
					maxIndex = j;
				}
			}

			if (max == Integer.MIN_VALUE) {
				System.out.println("Kth largest distinct element does not exist");
				return;
			}

			for (int j = 0; j < arr.length; j++) {

				if (arr[j] == max) {
					arr[j] = Integer.MIN_VALUE;
					// break; 
					// if we want to count duplicate elements also add break here
				}
			}
		}

		System.out.println("Kth Largest Distinct Element: " + max);
	}
}
