package com.collections.sorting;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class EmployeeDemo1_Driver {

	public static void main(String[] args) {
		Employee_ComparableDemo1 e1 = new Employee_ComparableDemo1(104, "Aarav", 4500);
		Employee_ComparableDemo1 e2 = new Employee_ComparableDemo1(101, "Priya", 1500);
		Employee_ComparableDemo1 e3 = new Employee_ComparableDemo1(107, "Rohan", 3500);
		Employee_ComparableDemo1 e4 = new Employee_ComparableDemo1(102, "Ananya", 2500);
		Employee_ComparableDemo1 e5 = new Employee_ComparableDemo1(105, "Vikram", 5500);
		Employee_ComparableDemo1 e6 = new Employee_ComparableDemo1(103, "Meera", 3500);
		Employee_ComparableDemo1 e7 = new Employee_ComparableDemo1(108, "Karthik", 1200);
		Employee_ComparableDemo1 e8 = new Employee_ComparableDemo1(106, "Sneha", 4800);

		List<Employee_ComparableDemo1> empList = new ArrayList<>();
		empList.add(e1);
		empList.add(e2);
		empList.add(e3);
		empList.add(e4);
		empList.add(e5);
		empList.add(e6);
		empList.add(e7);
		empList.add(e8);

		Collections.sort(empList);

		for (Employee_ComparableDemo1 e : empList) {
			System.out.println(e);
		}

	}

}
