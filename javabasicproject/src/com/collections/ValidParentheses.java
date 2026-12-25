/*Write a Java program to check if a given string of brackets (), {}, [] is valid using a Stack.
 * Push opening brackets into the stack and pop when a matching closing bracket is found.
 * If stack is empty at the end, print true, otherwise print false.package com.collections
*/

package com.collections;

import java.util.Stack;

public class ValidParentheses {

	public static boolean isValidPar(String str) {
		Stack<Character> s = new Stack<>();

		for (int i = 0; i < str.length(); i++) {
			char c = str.charAt(i);

			if (c == '{' || c == '(' || c == '[') {
				s.push(c);
			} else if (c == '}' || c == ')' || c == ']') {
				if (s.isEmpty()) {
					return false;
				}

				char top = s.pop();

				if (
						(c == ')' && top != '(') || 
						(c == '}' && top != '{') || 
						(c == ']' && top != '[')) 
				{
					return false;
				}
			}
		}
		return s.isEmpty();
	}

	public static void main(String[] args) {
		String str = "({[]})";

		System.out.println(isValidPar(str));
	}
}