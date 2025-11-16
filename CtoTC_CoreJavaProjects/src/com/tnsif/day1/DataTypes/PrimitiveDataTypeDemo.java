package com.tnsif.day1.DataTypes;
public class PrimitiveDataTypeDemo {
	public static void main(String[] args) {
		  // Integer types
        byte b = 10;          // 1 byte
        short s = 1000;       // 2 bytes
        int i = 100000;       // 4 bytes
        long l = 10000000000L; // 8 bytes, 'L' needed for long literal
        // Floating point types
        float f = 12.34f;     // 4 bytes, 'f' needed for float literal
        double d = 123.456;   // 8 bytes
        // Character type
        char c = 'A';         // 2 bytes (stores a single character)
        // Boolean type
        boolean bool = true;  // true or false
        // Display values
        System.out.println("---- Primitive Data Types ----");
        System.out.println("byte value: " + b);
        System.out.println("short value: " + s);
        System.out.println("int value: " + i);
        System.out.println("long value: " + l);
        System.out.println("float value: " + f);
        System.out.println("double value: " + d);
        System.out.println("char value: " + c);
        System.out.println("boolean value: " + bool);
	}
}
/*Primitive data types are the most basic types in Java.
Integer types: byte, short, int, long — used for whole numbers.
Floating point types: float, double — used for decimal numbers.
Character type: char — stores a single character using Unicode.
Boolean type: boolean — stores true or false.
Each data type has a fixed size in memory.*/