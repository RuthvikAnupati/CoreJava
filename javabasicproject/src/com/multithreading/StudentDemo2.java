package com.multithreading;

public class StudentDemo2 extends Thread {
	int id;
	String name;
	int attendance;

	StudentDemo2(int id, String name, int attendance) {
		this.id = id;
		this.name = name;
		this.attendance = attendance;
	}

	@Override
	public void run() {
		System.out.println(id + " " + name + " " + attendance);
	}

	public static void main(String[] args) {
		StudentDemo2 s1 = new StudentDemo2(1, "mike", 90);
		StudentDemo2 s2 = new StudentDemo2(2, "alex", 92);
		StudentDemo2 s3 = new StudentDemo2(3, "cary", 96);
		
		s1.start();
		s2.start();
		s3.start();
	}

}
