package com.tnsif.day11.ArrayOperations;

public class ArrayOperationsDemo
{
		 public static void main(String[] args)
		 {
		        int[] arr = {10, 20, 30, 40, 50};

		        ArrayOperations a1 = new ArrayOperations(arr);

		        a1.displayArray();
		        System.out.println("Element at position 2 is: " + a1.getElement(2));
		    }
}
