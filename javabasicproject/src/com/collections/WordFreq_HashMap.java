// Write a Java program to count the frequency of each word in a sentence using HashMap

package com.collections;

import java.util.HashMap;

public class WordFreq_HashMap {

	public static void main(String[] args) {
		String passage = "Small waves rolled onto the quiet shore, and small shells scattered across the wet sand. A bright boat drifted near the shore while birds circled high in the bright morning sky. By noon, the sand grew warm, and the quiet breeze carried the scent of salt across the shore.";

		String[] words = passage.split(" ");

		HashMap<String, Integer> map = new HashMap<>();

		for (String word : words) {
			if (map.containsKey(word)) {
				map.put(word, map.get(word) + 1);
			} else {
				map.put(word, 1);
			}
		}
		System.out.println(map);
	}

}
