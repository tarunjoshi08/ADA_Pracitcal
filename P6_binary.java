/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package tarun_240760107186;

import java.util.Arrays;
import java.util.Random;

/**
 *
 * @author nikunjjoshi
 */
public class P6_binary {
    
    // Binary Search Method
    public static int binarySearch(int[] arr, int key) {
        int low = 0, high = arr.length - 1;

        while (low <= high) {
            int mid = (low + high) / 2;

            if (arr[mid] == key)
                return mid;
            else if (arr[mid] < key)
                low = mid + 1;
            else
                high = mid - 1;
        }
        return -1; // not found
    }


    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        
         int size = 10000; // large dataset
        int[] arr = new int[size];

        // Generate random data
        Random rand = new Random();
        for (int i = 0; i < size; i++) {
            arr[i] = rand.nextInt(100000);
        }

        // IMPORTANT: sort array before binary search
        Arrays.sort(arr);

        int key = arr[size / 2]; // element to search

        // Start time
        long startTime = System.nanoTime();

        int result = binarySearch(arr, key);

        // End time
        long endTime = System.nanoTime();

        long duration = endTime - startTime;

        if (result != -1)
            System.out.println("Element found at index: " + result);
        else
            System.out.println("Element not found");

        System.out.println("Execution Time: " + duration + " nanoseconds");
        System.out.println("Execution Time: " + (duration / 1_000_000) + " milliseconds");
   
    }
    
}
