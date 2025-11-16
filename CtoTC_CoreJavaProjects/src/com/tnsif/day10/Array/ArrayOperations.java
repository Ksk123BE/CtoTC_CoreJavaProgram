package com.tnsif.day10.Array;
public class ArrayOperations {
    public static void main(String[] args) {

        int[] arr = new int[5];   // fixed-size array
        int n = 0;                // current number of elements

        // ----- INSERT -----
        arr[n++] = 10;
        arr[n++] = 20;
        arr[n++] = 30;

        // ----- DISPLAY -----
        System.out.println("Array elements:");
        for (int i = 0; i < n; i++) {
            System.out.print(arr[i] + " ");
        }
        System.out.println();

        // ----- SEARCH -----
        int searchValue = 20;
        boolean found = false;
        for (int i = 0; i < n; i++) {
            if (arr[i] == searchValue) {
                System.out.println("\n" + searchValue + " found at index " + i);
                found = true;
                break;
            }
        }
        if (!found) System.out.println("\n" + searchValue + " not found");

        // ----- DELETE -----
        int deleteValue = 20;
        for (int i = 0; i < n; i++) {
            if (arr[i] == deleteValue) {
                // shift elements left
                for (int j = i; j < n - 1; j++) {
                    arr[j] = arr[j + 1];
                }
                n--;  
                break;
            }
        }

        // Display after deletion
        System.out.println("\nArray after deletion:");
        for (int i = 0; i < n; i++) {
            System.out.print(arr[i] + " ");
        }
    }
}
