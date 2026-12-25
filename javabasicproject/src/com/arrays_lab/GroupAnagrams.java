/* Given an array of strings, group the anagrams together.
 * Input: ["eat","tea","tan","ate","nat","bat"]
 * Output: [["eat","tea","ate"],["tan","nat"],["bat"]]
*/
package com.arrays_lab;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;

public class GroupAnagrams {

	public static void main(String[] args) {
		String[] arr = { "eat", "tea", "tan", "ate", "nat", "bat" };

		HashMap<String, ArrayList<String>> map = new HashMap<>();

		for (String s : arr) {
			char[] ch = s.toCharArray();
			Arrays.sort(ch);

			String s1 = new String(ch);

			if (!map.containsKey(s1)) {
				map.put(s1, new ArrayList<>());
			}
			map.get(s1).add(s);
		}
		System.out.println(map);
	}
}
