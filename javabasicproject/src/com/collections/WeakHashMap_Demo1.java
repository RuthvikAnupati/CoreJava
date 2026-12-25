package com.collections;

import java.util.HashMap;
import java.util.Map;

class Employee{
	public String toString() {
		return "Employee";
	}
	protected void finalize() throws Throwable{
		System.out.println("finalize called");
	}
}

public class WeakHashMap_Demo1 {

	public static void main(String[] args) throws InterruptedException {
		Employee emp = new Employee();
		
		Map<Object, String>map = new HashMap<>();
		map.put(emp, "abc");
		
		System.out.println(map);
		emp=null;
		System.gc();
		Thread.sleep(5000);
		System.out.println(map);
	}

}
