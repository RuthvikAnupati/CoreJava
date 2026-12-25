package com.collections;


import java.util.Map;
import java.util.WeakHashMap;

class Employee1 {
	public String toString() {
		return "Employee";
	}

	protected void finalize() throws Throwable {
		System.out.println("finalize called");
	}
}

public class WeakHashMap_Demo2 {

	public static void main(String[] args) throws InterruptedException {
		Employee1 emp1 = new Employee1();

		Map<Object, String> map = new WeakHashMap<>();
		map.put(emp1, "abc");

		System.out.println(map);
		emp1 = null;
		System.gc();
		Thread.sleep(5000);
		System.out.println(map);
	}

}
