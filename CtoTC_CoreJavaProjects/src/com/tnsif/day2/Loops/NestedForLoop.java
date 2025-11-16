package com.tnsif.day2.Loops;

public class NestedForLoop 
{
	 public static void main(String[] args) 
	 {
	        System.out.println("Printing a 5x5 star (*) pattern:");

	        // Outer loop for rows
	        for (int i = 1; i <= 5; i++)
	        {
	            // Inner loop for columns
	            for (int j = 1; j <= 5; j++)
	            {
	                System.out.print("* ");  // print stars in the same line
	            }
	            System.out.println();  // move to next line after inner loop
	        }
	    }
}

