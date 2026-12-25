package com.collections;

import java.util.HashSet;
import java.util.Set;

public class SetDemo1 {

	public static void main(String[] args) {

		Set<Integer> s = new HashSet<>();
		s.add(10);
		s.add(16);
		s.add(1);
		s.add(7);
		s.add(4);
		s.add(6);
		s.add(4);
		s.add(12);
		s.add(34);
		s.add(49);
		s.add(32);
		s.add(1);
		s.add(25);

		System.out.println(s);
	}

}
