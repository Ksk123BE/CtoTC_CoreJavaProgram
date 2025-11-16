package com.tnsif.day4.FirstPackage;
import java.util.Scanner;
public class PersonDemo {
	public static void main(String args[]) {
	        Person p1 = new Person(); // Default constructor
	        Scanner sc = new Scanner(System.in);

	        String name, city;
	        int age;

	        // --- First Person Input ---
	        System.out.println("Enter Person details : Name, Age and City");

	        // Use nextLine() properly after nextInt()
	        name = sc.nextLine();       // reads name
	        age = sc.nextInt();         // reads age
	        sc.nextLine();              // consumes the leftover newline
	        city = sc.nextLine();       // reads city

	        // Set values using setter methods
	        p1.setPersonName(name);
	        p1.setPersonAge(age);
	        p1.setPersonCity(city);

	        // Display the data
	        System.out.println("\nPerson Details:");
	        System.out.println("Name : " + p1.getPersonName() +
	                "\tAge : " + p1.getPersonAge() +
	                "\tCity : " + p1.getPersonCity());

	        // --- Second Person Input ---
	        System.out.println("\nEnter another Person details : Name, Age and City");

	        name = sc.nextLine();       // read name
	        age = sc.nextInt();         // read age
	        sc.nextLine();              // consume newline
	        city = sc.nextLine();       // read city

	        // Use parameterized constructor
	        p1 = new Person(name, age, city);

	        System.out.println("\nPerson Details:");
	        System.out.println("Name : " + p1.getPersonName() +
	                "\tAge : " + p1.getPersonAge() +
	                "\tCity : " + p1.getPersonCity());

	        sc.close();
	    }
    }

