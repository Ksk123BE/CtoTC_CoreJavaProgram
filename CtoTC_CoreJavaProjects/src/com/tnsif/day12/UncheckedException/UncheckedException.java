package com.tnsif.day12.UncheckedException;
public class UncheckedException 
{
	public static void main(String[] args) 
	{
		try 
		{
            int a = 10, b = 0;
            int result = a / b; // ArithmeticException
            System.out.println("Result: " + result);
        } 
		catch (ArithmeticException e) 
		{
            System.out.println("Error: Cannot divide by 0!");
        }

        try
        {
            int[] arr = {1, 2, 3};
            System.out.println(arr[5]); // ArrayIndexOutOfBoundsException
        } catch (ArrayIndexOutOfBoundsException e) 
        {
            System.out.println("Error: Array index is out of range!");
        }

        try 
        {
            String str = getString(); // calling helper method
            System.out.println(str.length()); //  NullPointerException
        } catch (NullPointerException e)
        {
            System.out.println("Error: Null value found!");
        }
    }

    static String getString() //ForNullPointerException
    {     
        return null;
    }
}
