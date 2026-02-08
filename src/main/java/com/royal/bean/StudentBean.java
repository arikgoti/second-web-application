package com.royal.bean;

public class StudentBean {

	private int id;
	private String name;
	private int marks;
	private int std;
	
	public StudentBean()
	{
		
	}

	public StudentBean(int id, String name, int marks, int std) {
		this.id = id;
		this.name = name;
		this.marks = marks;
		this.std = std;
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public int getMarks() {
		return marks;
	}

	public void setMarks(int marks) {
		this.marks = marks;
	}

	public int getStd() {
		return std;
	}

	public void setStd(int std) {
		this.std = std;
	}
	
	
}
