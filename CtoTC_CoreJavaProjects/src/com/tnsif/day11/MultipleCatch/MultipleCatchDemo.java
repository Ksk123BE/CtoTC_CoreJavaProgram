package com.tnsif.day11.MultipleCatch;

public class MultipleCatchDemo {

	public static void main(String[] args) {
		try {
            int[] arr = {10, 20, 30};
            System.out.println(arr[5]); // ArrayIndexOutOfBoundsException
            int result = 10 / 0;        // ArithmeticException
            System.out.println("Result: " + result);
        } 
        catch (ArithmeticException e) {
            System.out.println("Error: Division by zero.");
        } 
        catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Error: Invalid array index.");
        } 
        catch (Exception e) {
            System.out.println("General exception occurred.");
        }

	}

}
