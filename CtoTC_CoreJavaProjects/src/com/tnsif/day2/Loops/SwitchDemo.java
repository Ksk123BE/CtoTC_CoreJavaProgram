package com.tnsif.day2.Loops;
public class SwitchDemo {
	 public static void main(String[] args) {
	        System.out.println("Days of the week using for and switch:");
	        // Using for loop to print numbers 1–7 (representing days)
	        for (int day = 1; day <= 7; day++) {
	            switch (day) {
	                case 1:
	                    System.out.println(day + " - Monday");
	                    break;
	                case 2:
	                    System.out.println(day + " - Tuesday");
	                    break;
	                case 3:
	                    System.out.println(day + " - Wednesday");
	                    break;
	                case 4:
	                    System.out.println(day + " - Thursday");
	                    break;
	                case 5:
	                    System.out.println(day + " - Friday");
	                    break;
	                case 6:
	                    System.out.println(day + " - Saturday");
	                    break;
	                case 7:
	                    System.out.println(day + " - Sunday");
	                    break;
	                default:
	                    System.out.println("Invalid day!");
	                    break;
	            }
	        }
	    }
}
