package com.tnsif.day4.FirstPackage;

public class Person {
	 private String personName;
	    private int personAge;
	    private String personCity;

	    public Person() {
	        System.out.println("Default Constructor");
	    }

	    public Person(String name, int age, String city) {
	        personName = name;
	        personAge = age;
	        personCity = city;
	        System.out.println("Parameterized Constructor");
	    }

	    public void setPersonName(String name) {
	        personName = name;
	    }

	    public void setPersonAge(int age) {
	        personAge = age;
	    }

	    public void setPersonCity(String city) {
	        personCity = city;
	    }

	    public String getPersonName() {
	        return personName;
	    }

	    public int getPersonAge() {
	        return personAge;
	    }

	    public String getPersonCity() {
	        return personCity;
	    }
}
