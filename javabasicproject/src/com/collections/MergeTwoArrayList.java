/*1.You have two sorted lists of student roll numbers. You need to merge them into one single list and sort it.
 * Task:
 * 1. Create list1 = [1, 3, 5]
 * 2. Create list2 = [2, 4, 6]
 * 3. Merge both into a new ArrayList called merged
 * 4. Print the final list as sorted
*/

package com.collections;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class MergeTwoArrayList {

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
		mergeList.addAll(list1);
		mergeList.addAll(list2);

		Collections.sort(mergeList);
		System.out.println(mergeList);
	}

}
