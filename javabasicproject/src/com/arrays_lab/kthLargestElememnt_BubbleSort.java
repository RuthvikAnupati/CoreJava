/*Write a Java Program to find the K’th largest element in given integer array?
 * int[] a={4,5,7,1,3}
 * int k=3
 * output: 4
 */

package com.arrays_lab;

import java.util.Arrays;

public class kthLargestElememnt_BubbleSort {

	public static void main(String[] args) {
		int[] a={4,5,7,1,3};
		int k=3;
		
		int n = a.length;
		boolean swapped;
		
		for(int i =0;i<n-1;i++) {
			swapped = false;
			for(int j =0;j<n-1-i;j++) {
				if(a[j]>a[j+1]) {
					int temp = a[j];
					a[j] = a[j+1];
					a[j+1] = temp;
					swapped = true;
				}
			}
			if(!swapped) {
				break;
			}
		}
		System.out.println(Arrays.toString(a));
		System.out.println(a[k-1]);
		
	}

}
