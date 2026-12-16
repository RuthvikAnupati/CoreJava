package com.practise;

class Address {
	String city;

	public Address(String city) {
		this.city = city;
	}
}

class Employee {
	int id;
	String name;
	Address address;

	public Employee(int id, String name, Address address) {
		this.id = id;
		this.name = name;
		this.address = address;
	}

	public Employee(Employee e) {
		this.id = e.id;
		this.name = e.name;
		this.address = e.address;
	}
}

public class ShallowCopy {

	public static void main(String[] args) {
		Address a1 = new Address("Hyd");

		Employee e1 = new Employee(101, "Ruthvik", a1);

		Employee e2 = new Employee(e1);

		System.out.println(e1.address.city);
		System.out.println(e2.address.city);
		System.out.println("e1 ID : " + e1.id + " e2 ID : " + e2.id);

		e2.address.city = "Bangalore";
		e2.id = 102;

		System.out.println(e1.address.city);
		System.out.println(e2.address.city);
		System.out.println("e1 ID : " + e1.id + " e2 ID : " + e2.id);
	}

}
