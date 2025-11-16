package com.tnsif.day5.hierarchical_inhinheritance;

public class Student extends Person {
	String className;
    float percentage;

    public Student(String name, String city, String className, float percentage) {
        super(name, city);
        this.className = className;
        this.percentage = percentage;
    }

    public void showStudent() {
        showPerson();
        System.out.println("Class: " + className + ", Percentage: " + percentage);
    }
}