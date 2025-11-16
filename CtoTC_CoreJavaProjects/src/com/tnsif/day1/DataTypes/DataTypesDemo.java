package com.tnsif.day1.DataTypes;

public class DataTypesDemo {

	public static void main(String[] args) {
		int value1 = 9 / 2;          // Integer division
        float value2 = 101f / 61f;   // Float division
        double value3 = 10.0 / 6.0;  // Double division
        float value4 = 5 / 2.5f;     // Mixed division (int and float)

        // Display results
        System.out.println("value1 = " + value1);
        System.out.println("value2 = " + value2);
        System.out.println("value3 = " + value3);
        System.out.println("value4 = " + value4);

        // Simple percentage calculation
        int marks = 86;
        int totalMarks = 100;
        double percentage = (marks * 100.0) / totalMarks;

        System.out.println("Marks = " + marks + "/" + totalMarks);
        System.out.println("Percentage = " + percentage + "%");
	}

}

/* 9 / 2 → both are integers → result is integer (4)

101f / 61f → both are floats → result is float (~1.6557)

10.0 / 6.0 → both are doubles → result is double (~1.6667)

5 / 2.5f → mixed (int + float) → result promoted to float (2.0)

(86 * 100.0) / 100 = 86.0 */