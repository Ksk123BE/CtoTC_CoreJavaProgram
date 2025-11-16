package com.tnsif.day1.DataTypes;
public class IdentifiersDemo {
	public static void main(String[] args) {
		// Valid identifiers example
        int age = 20;                // variable name
        float salaryAmount = 45000.50f; // variable name with camelCase
        char grade = 'A';             // single character variable
        boolean isPassed = true;      // boolean variable
        // Constants (by convention, all uppercase)
        final double PI = 3.14159;  
        // Display values
        System.out.println("Age: " + age);
        System.out.println("Salary: " + salaryAmount);
        System.out.println("Grade: " + grade);
        System.out.println("Passed: " + isPassed);
        System.out.println("Value of PI: " + PI);
        // Valid identifiers example2 
		int $number = 20; //starts with $
		System.out.println("value of the number variable is : "+ $number);
		String studentName="Kirutika"; //use camelcase
		System.out.println("value is : "+ studentName);
	}
}
/*1. Identifiers are names given to variables, constants, methods, or classes.
  2.Rules for valid identifiers:
    * Must start with a letter, $, or _ (cannot start with a digit).
    * keyword cannot be identifier
	* Can contain letters, digits, $,hyphen or _.
	* do not add space within identifier
	* Cannot be a reserved keyword (like int, class, if).
	* Case-sensitive (age ≠ Age).
  3. Constants are identifiers declared with final (cannot change value).*/