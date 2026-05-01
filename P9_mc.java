/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package tarun_240760107186;

import java.util.Arrays;

/**
 *
 * @author nikunjjoshi
 */
public class P9_mc {
    
    public static int minCoins(int[] coins, int amount) {

        int[] dp = new int[amount + 1];

        // Initialize with large value
        Arrays.fill(dp, amount + 1);

        dp[0] = 0;

        // Build DP table
        for (int i = 1; i <= amount; i++) {
            for (int coin : coins) {

                if (coin <= i) {
                    dp[i] = Math.min(dp[i], dp[i - coin] + 1);
                }
            }
        }

        // If not possible
        return dp[amount] > amount ? -1 : dp[amount];
    }


    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        
        int[] coins = {1, 2, 5, 10};
        int amount = 27;

        long startTime = System.nanoTime();

        int result = minCoins(coins, amount);

        long endTime = System.nanoTime();

        if (result != -1)
            System.out.println("Minimum coins required: " + result);
        else
            System.out.println("Change not possible");

        long duration = endTime - startTime;

        System.out.println("Execution Time: " + duration + " nanoseconds");
        System.out.println("Execution Time: " + (duration / 1_000_000) + " milliseconds");
    }
    
}
