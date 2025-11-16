package com.tnsif.day11.StringOperations;
import java.util.InputMismatchException;
import java.util.Scanner;
public class StringOperations 
{
	public static void main(String[] args) 
	{
		 try 
		 {
			 Scanner sc = new Scanner(System.in);
		     String message, subStr;
		     int startIndex, endIndex;

		     System.out.print("Enter a message: ");
		     message = sc.nextLine();

		     System.out.print("Enter start index: ");
		     startIndex = sc.nextInt();

		     System.out.print("Enter end index: ");
		     endIndex = sc.nextInt();

		     subStr = message.substring(startIndex, endIndex);
		     System.out.println("Extracted substring: " + subStr);
		     sc.close();

		  } 
		 catch (StringIndexOutOfBoundsException e) 
		 {
		    System.err.println("Error: Invalid index values entered!");
		  } 
		 catch (InputMismatchException e) 
		 {
		    System.err.println("Error: Please enter only numbers for indexes!");
		 } catch (Exception e) 
		 {
		    System.err.println("Error: " + e.getMessage());
		 }
		   
	}
}	

