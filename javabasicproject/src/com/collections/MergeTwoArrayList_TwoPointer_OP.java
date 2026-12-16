/*1.You have two sorted lists of student roll numbers. You need to merge them into one single list and sort it.
 * Task:
 * 1. Create list1 = [1, 3, 5]
 * 2. Create list2 = [2, 4, 6]
 * 3. Merge both into a new ArrayList called merged
 * 4. Print the final list as sorted
*/
package com.collections;

import java.util.ArrayList;
import java.util.List;

public class MergeTwoArrayList_TwoPointer_OP {

	public static void main(String[] args) {
		List<Integer> list1 = new ArrayList<>();
		list1.add(1);
		list1.add(3);
		list1.add(5);

		List<Integer> list2 = new ArrayList<>();
		list2.add(2);
		list2.add(4);
		list2.add(6);

		List<Integer> mergeList = new ArrayList<>();

		int i = 0, j = 0;

		while (i < list1.size() && j < list2.size()) {
			if (list1.get(i) < list2.get(j)) {
				mergeList.add(list1.get(i++));
			} else {
				mergeList.add(list2.get(j++));
			}
		}
		while (i < list1.size()) {
			mergeList.add(list1.get(i++));
		}
		while (j < list2.size()) {
			mergeList.add(list2.get(j++));
		}
		System.out.println(mergeList);
	}
}
