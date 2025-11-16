package com.tnsif.day2.Loops;

public class OperatorsDemo {
	public static void main(String[] args) {
        int a = 10;
        int b = 20;

        System.out.println("Before operations: a = " + a + ", b = " + b);

        // Increment and decrement operations
        a++;   // a = 11
        b--;   // b = 19

        System.out.println("After increment/decrement: a = " + a + ", b = " + b);

        // Arithmetic operation
        int c = a + b;
        System.out.println("Sum of a and b: " + c);

        // Ternary operator demonstration
        int x = (a > b) ? a : b; // returns the larger value
        System.out.println("Greater number is: " + x);
    }
}
