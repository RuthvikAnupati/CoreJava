package com.collections.sorting;

public class Employee_ComparableDemo1 implements Comparable<Employee_ComparableDemo1> {

	int age;
	String name;
	int sal;

	public Employee_ComparableDemo1(int age2, String name2, int sal2) {
		this.age = age2;
		this.name = name2;
		this.sal = sal2;
	}

	@Override
	public String toString() {
		return "Employee_ComparableDemo1 [age=" + age + ", " 
	+ "name=" + name + ", sal=" + sal + "]";
	}

	@Override
	public int compareTo(Employee_ComparableDemo1 o) {
		if (this.sal < o.sal) {
			return -1;
		} else if (this.sal > o.sal) {
			return 1;
		} else {
			return 0;
		}
	}
}
