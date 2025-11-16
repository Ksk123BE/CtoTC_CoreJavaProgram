package com.tnsif.day5.hierarchical_inhinheritance;

public class Person {
	 String name;
	    String city;

	    public Person() {
	        System.out.println("Person: Default Constructor");
	        name = "Amit";
	        city = "Pune";
	    }

	    public Person(String name, String city) {
	        this.name = name;
	        this.city = city;
	    }

	    public void showPerson() {
	        System.out.println("Name: " + name + ", City: " + city);
	    }
}
