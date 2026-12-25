/*Write a Java Program to find the frequency of the characters in a string using HashMap 
 * 
 *Input :-Hello
 *Output:- H -> 1
 *         e-> 1
 *         l-> 2
 *         o -> 1
*/
package com.collections;

import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class CharFreq_HashMap {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a String : ");
		String string = sc.nextLine();

		Map<Character, Integer> map = new HashMap<>();

		char[] c = string.toCharArray();
		
		for(char ch : c) {
			if(map.containsKey(ch)) {
				map.put(ch, map.get(ch)+1);
			}else {
				map.put(ch, 1);
			}
		}
		System.out.println(map);

		sc.close();

	}

}
