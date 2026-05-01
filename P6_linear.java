/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package tarun_240760107186;

import java.util.Random;


/**
 *
 * @author nikunjjoshi
 */
public class P6_linear {
    
    // Linear Search Method
    public static int linearSearch(int[] arr, int key) {

        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == key) {
                return i; // element found
            }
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

        int key = arr[size - 1]; // worst-case search (last element)

        // Start time
        long startTime = System.nanoTime();

        int result = linearSearch(arr, key);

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
