/*Given a nested Object[] array containing integers and other nested Object[] arrays, 
 * write a Java program to find the sum of all integers in the Object array.
 * 
 * Input: Object[] arr = { 10, new Object[]{20, 90}, 40, new Object[]{50, new Object[]{60, 70}} };
 * Output: Sum of integers = 340
*/

package com.arrays_lab;

public class NestedObjectArraySum {

	public static int findSum(Object[] arr) {
		int sum = 0;

		for (Object obj : arr) {
			if (obj instanceof Integer) {
				sum = sum + (Integer) obj;
			} else {
				sum = sum + findSum((Object[]) obj);
			}
		}
		return sum;
	}
	public static void main(String[] args) {

		Object[] arr = { 10, new Object[] { 20, 90 }, 40, 
				new Object[] { 50, new Object[] { 60, 70 } } };

		int sum = findSum(arr);
		System.out.println(sum);
	}
}