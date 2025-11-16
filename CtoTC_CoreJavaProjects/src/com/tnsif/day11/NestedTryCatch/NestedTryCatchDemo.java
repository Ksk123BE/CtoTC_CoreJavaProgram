package com.tnsif.day11.NestedTryCatch;

public class NestedTryCatchDemo 
{
	public static void main(String[] args) 
	{
	  try {
          try {
              System.out.println(10 / 0);
          } catch (ArithmeticException e) {
              System.out.println("Inner exception occured");
          }
          int[] arr = {1, 2, 3};
          System.out.println(arr[5]);
      } catch (ArrayIndexOutOfBoundsException e) {
          System.out.println("Outer exception occured");
      }
	}
}


