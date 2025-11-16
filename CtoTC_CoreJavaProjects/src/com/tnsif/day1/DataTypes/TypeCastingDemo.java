package com.tnsif.day1.DataTypes;

public class TypeCastingDemo {

	public static void main(String[] args) {
		 System.out.println("---- Widening / Implicit Type Casting ----");
	        // byte → int
	        byte b = 10;
	        int i = b;  // automatically promoted to int
	        System.out.println("byte to int: " + i);

	        // float → double
	        float f = 22.14f;
	        double d = f;  // automatically promoted to double
	        System.out.println("float to double: " + d);

	        // char → int (ASCII code)
	        char ch = 'A';
	        int i3 = ch;
	        System.out.println("char 'A' to int: " + i3);

	        // Unicode character → int
	        char var1 = '\u00A7'; // § symbol
	        int i4 = var1;
	        System.out.println("Unicode char '\\u00A7' to int: " + i4);

	        System.out.println("\n---- Narrowing / Explicit Type Casting ----");

	        // double → long
	        double f1 = 10.52f;
	        long l = (long) f1; // decimal truncated
	        System.out.println("double 10.52 → long: " + l);

	        // long → int (may lose data)
	        long l1 = 923372036854775806L;
	        int i2 = (int) l1; // narrowing, large value truncated
	        System.out.println("long to int: " + i2);

	        // float → int
	        float f2 = 34.56f;
	        int i1 = (int) f2; // decimal truncated
	        System.out.println("float 34.56 → int: " + i1);

	        // byte → char
	        byte b1 = 90;
	        char ch1 = (char) b1; // converts to ASCII character
	        System.out.println("byte 90 → char: " + ch1);
	    }
	}
	
/* 1.Widening / Implicit Casting
	byte → int: safe, automatic. 10 → 10
	float → double: safe, automatic. 22.14 → 22.14
	char → int: gets ASCII code. 'A' → 65
	Unicode char → int: converts Unicode character to its code. '§' → 167
 
 2.Narrowing / Explicit Casting
double → long: decimal truncated. 10.52 → 10
long → int: large number truncated (data loss possible)
float → int: decimal truncated. 34.56 → 34
byte → char: converts numeric value to ASCII character. 90 → 'Z'  */