package com.tnsif.hw.day5;

public class Student extends Person {
	private String id;
	private String course;
	
	public Student(String name, int age, String city, String id, String course) {
		super(name,age,city);
		this.id = id;
		this.course = course;
	}
	public String getId() {
		return id;
	}
	public void setId(String id) {
		this.id = id;
	}
	public String getCourse() {
		return course;
	}
	public void setCourse(String course) {
		this.course = course;
	}
	public void displayInfo() {
		System.out.println("--Student Details--");
		super.displayInfo();
		System.out.println("Student ID:"+id);
		System.out.println("Course:"+course);
		
	}
	@Override
	public String toString() {
		return "Student ["
				+"name="+getName()+","
				+"age="+getAge()+","
				+"city="+getCity()+","
				+ "sid=" + id + ", "
				+ "course=" + course + "]";
	}

}
