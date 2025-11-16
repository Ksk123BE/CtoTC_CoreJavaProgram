package com.tnsif.day10.Array;

public class MultiDimensional {
	    public static void main(String[] args) {

	        // 2D array (3 rows and 3 columns)
	        int[][] numbers = {
	            {1, 2, 3},
	            {4, 5, 6},
	            {7, 8, 9}
	        };

	        // Displaying the 2D array
	        System.out.println("2D Array:");
	        for (int i = 0; i < numbers.length; i++) {
	            for (int j = 0; j < numbers[i].length; j++) {
	                System.out.print(numbers[i][j] + " ");
	            }
	            System.out.println();
	        }
	    }
	}


