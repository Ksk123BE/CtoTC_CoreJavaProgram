package com.tnsif.day2.Loops;

public class Continue {
	public static void main(String[] args) 
	{
		//Example1
		for (int k = 5; k < 15; k++)
		{
		// Odd numbers are skipped
		if (k%2 != 0)
		continue;
		// Even numbers are printed
		System.out.print(k + " ");
		}
		//Example 2
		System.out.println("\n Printing numbers from 1 to 10, skipping 5:");
		 for (int i = 1; i <= 10; i++) 
		 {
		            if (i == 5)
		            {
		                continue; // Skip the rest of this iteration
		            }
		            System.out.println(i);
		  }

		        System.out.println("Loop completed!");
		}
	}

