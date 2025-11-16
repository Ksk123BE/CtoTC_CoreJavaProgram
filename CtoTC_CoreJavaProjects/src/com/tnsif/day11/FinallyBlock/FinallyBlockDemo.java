package com.tnsif.day11.FinallyBlock;

public class FinallyBlockDemo {

	public static void main(String[] args) {
		 try {
	            int a = 10 / 0;  // This will cause an exception
	            System.out.println("Result: " + a);
	        } catch (ArithmeticException e) {
	            System.out.println("Exception: Division by zero.");
	        } finally {
	            System.out.println("Finally block executed.");
	        }

	}

}
