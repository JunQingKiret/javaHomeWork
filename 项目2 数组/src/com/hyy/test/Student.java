package com.hyy.test;

public class Student {
	private String name;
	private double grade;
	public static String teacher;
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public double getGrade() {
		return grade;
	}
	public void setGrade(double grade) {
		this.grade = grade;
	}
	public Student(String name, double grade) {
		super();
		this.name = name;
		this.grade = grade;
	}
	public Student() {
		super();
	}
	@Override
	public String toString() {
		return "Student [name=" + name + ", grade=" + grade + ", teacher="+ teacher+"]";
	}
	
	
}
