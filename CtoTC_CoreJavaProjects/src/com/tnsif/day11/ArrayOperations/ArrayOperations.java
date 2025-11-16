package com.tnsif.day11.ArrayOperations;

public class ArrayOperations {
	
	 int intArray[];

	    // Default constructor
	    public ArrayOperations() {}

	    // Parameterized constructor
	    public ArrayOperations(int[] intArray) {
	        this.intArray = intArray;
	    }

	    // Display all array elements
	    public void displayArray() {
	        for (int no : intArray) {
	            System.out.println("Element: " + no);
	        }
	    }

	    // Get element by position
	    public int getElement(int position) {
	        return intArray[position];
	    }
}
