package com.tnsif.hw.day5;

public class Person {
	private String name;
	public Person(String name, int age, String city) {
		super();
		this.name = name;
		this.age = age;
		this.city = city;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public int getAge() {
		return age;
	}
	public void setAge(int age) {
		this.age = age;
	}
	public String getCity() {
		return city;
	}
	public void setCity(String city) {
		this.city = city;
	}
	
	public void displayInfo() {
		System.out.println("Name:"+name);
		System.out.println("Age:"+age);
		System.out.println("City:"+city);
		
	}
	private int age;
	private String city;
	@Override
	public String toString() {
		return "Person [name=" + name + ", age=" + age + ", city=" + city + "]";
	}
	


}
