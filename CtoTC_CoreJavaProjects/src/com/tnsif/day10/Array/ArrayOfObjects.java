package com.tnsif.day10.Array;

class Student {
    String name;
    int age;

    // Constructor
    Student(String name, int age) {
        this.name = name;
        this.age = age;
    }

    // Method to display data
    void display() {
        System.out.println("Name: " + name + ", Age: " + age);
    }
}

public class ArrayOfObjects {
    public static void main(String[] args) {

        // Creating an array of Student objects
        Student[] students = new Student[3];

        // Initializing objects
        students[0] = new Student("Alice", 20);
        students[1] = new Student("Bob", 22);
        students[2] = new Student("Charlie", 19);

        // Displaying data
        for (Student s : students) {
            s.display();
        }
    }
}

	

	

