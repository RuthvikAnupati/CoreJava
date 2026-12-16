package com.practise;

class Addre {
	String town;

	public Addre(String town) {
		this.town = town;
	}

	public Addre(Addre a) {
		this.town = a.town;
	}
}

class Emp {
	int id;
	String name;
	Addre addre;

	public Emp(int id, String name, Addre addre) {
		this.id = id;
		this.name = name;
		this.addre = addre;
	}

	public Emp(Emp e) {
		this.id = e.id;
		this.name = e.name;
		this.addre = new Addre(e.addre);
	}
}

public class DeepCopy {
	public static void main(String[] args) {

		Addre a1 = new Addre("Hyd");

		Emp e1 = new Emp(101, "Ruthvik", a1);
		Emp e2 = new Emp(e1);

		System.out.println(e1.addre.town);
		System.out.println(e2.addre.town);

		System.out.println("e1 ID : " + e1.id + " e2 ID : " + e2.id);

		e2.addre.town = "Bangalore";
		e2.id = 102;

		System.out.println(e1.addre.town);
		System.out.println(e2.addre.town);

		System.out.println("e1 ID : " + e1.id + " e2 ID : " + e2.id);
	}
}