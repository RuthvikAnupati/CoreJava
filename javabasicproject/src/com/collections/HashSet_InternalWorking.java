package com.collections;

import java.util.HashSet;

public class HashSet_InternalWorking {

	public static void main(String[] args) {
		HashSet<Integer> set = new HashSet<>();

		set.add(10);
		set.add(20);
		set.add(30);
		set.add(26);
		set.add(42);
		set.add(50);
		set.add(60);
		set.add(70);
		set.add(11);
		set.add(27);

		System.out.println("After adding 10 elements:");
		for (int num : set) {
			System.out.print(num + " ");
		}
		System.out.println();
		System.out.println("Size: " + set.size());

		set.add(35);
		set.add(48);

		System.out.println("After adding 2 more elements:");
		for (int num : set) {
			System.out.print(num + " ");
		}
		System.out.println();
		System.out.println("Size: " + set.size());

		set.add(57);

		System.out.println("After adding 13th element:");
		for (int num : set) {
			System.out.print(num + " ");
		}
		System.out.println();
		System.out.println("Size: " + set.size());
	}

}
