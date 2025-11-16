package com.tnsif.day6.staticvariable;

public class Employee {
	int id;
	String name;
	static String company="Software Soln";// static variable
	Employee(int i, String n) { // Constructor
	     id = i;
	     name = n;
	 }
 // Method to display employee details
 void display() {
     System.out.println(id + " " + name + " " + company);
 }
}
