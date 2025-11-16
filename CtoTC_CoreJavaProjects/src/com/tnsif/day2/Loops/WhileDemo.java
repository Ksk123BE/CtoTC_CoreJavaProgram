package com.tnsif.day2.Loops;

public class WhileDemo {
	 public static void main(String[] args) 
	 {
	        int i = 1;  // initialization

	        System.out.println("Printing numbers from 1 to 5 using while loop:");

	        while (i <= 5)
	        {   // condition
	            System.out.println(i);
	            i++;           // increment
	        }
	 }
}
/* Initialization: i = 1 → sets the starting point.
Condition: i <= 5 → loop continues as long as this is true.
Body: prints the value of i.
Increment: increases i by 1 each time.
When i becomes 6, the condition is false → loop stops.*/