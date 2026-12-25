
package com.jdbc.connectionDemo.model;

public class Student {

	private int stno;

	private String stname;

	private int marks;

	public int getStno() {
		return stno;
	}

	public void setStno(int stno) {
		this.stno = stno;
	}

	public String getStname() {
		return stname;
	}

	public void setStname(String stname) {
		this.stname = stname;
	}

	public int getMarks() {
		return marks;
	}

	public void setMarks(int marks) {
		this.marks = marks;
	}

	@Override
	public String toString() {
		return stno + ":" + stname + ":" + marks;
	}

}
