package com.tnsif.day2.Loops;

public class ForEachLoop {
	 public static void main(String[] args) {
	        // Example array
	        int[] numbers = {10, 20, 30, 40, 50};

	        System.out.println("Using for-each loop to print array elements:");

	        // For-each loop
	        for (int num : numbers) {  // num takes value of each element
	            System.out.println(num);
	        }

	        // Example with String array
	        String[] fruits = {"Apple", "Banana", "Mango"};

	        System.out.println("Fruits in the basket:");
	        for (String fruit : fruits) {
	            System.out.println(fruit);
	        }
	    }

}
/*The for-each loop is mainly used to traverse elements of arrays or collections easily, safely, and readably.*/