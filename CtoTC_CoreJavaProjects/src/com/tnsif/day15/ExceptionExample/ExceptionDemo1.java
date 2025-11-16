package com.tnsif.day15.ExceptionExample;
// use of try catch
//Exception handle
public class ExceptionDemo1 {	
		public static void main(String[] args) {
			// Exception Handle
		try {
		int x[]= {23,45,11};
		int c=x[4];
		System.out.println("C="+c);
		}
		catch(ArrayIndexOutOfBoundsException a)	
		{
			System.out.println("Next Line");
			}
		}
	}


