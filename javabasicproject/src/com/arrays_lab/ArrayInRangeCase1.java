/*Find the Inclusions of the 1D Array in 2D Array
 * Case 1:, Input: arr = [ [1, 2], [2, 10], [3, 9], [5, 8]]
 * Output: 0 1 1 0
 * Case 2: Input: arr = [ [1, 15], [2, 10], [4, 8], [20, 25]]
 * Output: 1 1 0 0
 * Explination: Each pair [start, end] represents a range. 
 * For every range, determine whether it is completely contained within another range in the given 2D array.
 * Print 1 if the range is included inside another range. Otherwise print 0.
*/

//// CASE 1 : Check any other elements range present within range of current range
package com.arrays_lab;

public class ArrayInRangeCase1 {

	public static void main(String[] args) {
		int[][] a = { { 1, 2 }, { 2, 10 }, {1 , 9 }, { 5, 8 } };


		for (int i = 0; i < a.length; i++) {
			int check = 0;

			for (int j = 0; j < a.length; j++) {
				if (a[i][0] >= a[j][0] && a[i][1] <= a[j][1] && i!=j) {
					check = 1;
					break;
				}
			}
			System.out.println(check);

		}

	}

}
