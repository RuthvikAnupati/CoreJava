// Write a Java program to find duplicate values in a HashMap.

package com.collections;

import java.util.HashMap;
import java.util.Map;

public class Duplicates_HashMap {

	public static void main(String[] args) {
		String sent = "Red leaves fell onto the cold ground.The cold wind blew the red leaves away.Soon the ground turned white with cold snow.";

		String[] words = sent.toLowerCase().split(" ");

		HashMap<String, Integer> map = new HashMap<>();

//		for (String word : words) {
//			if (map.containsKey(word)) {
//				map.put(word, map.get(word) + 1);
//			} else {
//				map.put(word, 1);
//			}
//		}
//		for (Map.Entry<String, Integer> entry : map.entrySet()) {
//			if (entry.getValue() > 1) {
//				System.out.println(entry.getKey() + " -> " + entry.getValue() + " times");
//			}
//		}

		/// OTHER METHOD
		for (String word : words) {
			if (map.containsKey(word)) {
				int count = map.get(word) + 1;
				map.put(word, count);

				if (count == 2) {
					System.out.println(word);
				}
			} else {
				map.put(word, 1);
			}
		}
		System.out.println(map);
	}

}
