/*Write a Java program that uses the Stack class to simulate an undo operation. 
 * Push each entered word onto the stack, then remove the most recently entered word using pop(). 
 * Display the remaining words.
 * Input Words: Java, SQL, HTML
 * Undo: 1
 * Output : [Java, SQL]
*/
package com.collections;

import java.util.Stack;

public class StackPopDemo1 {

	public static void main(String[] args) {
		Stack<String> s = new Stack<>();

		s.push("JAVA");
		s.push("SQL");
		s.push("HTML");

		System.out.println(s);

		s.pop();
		System.out.println(s);
	}

}
