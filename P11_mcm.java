/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package tarun_240760107186;

/**
 *
 * @author nikunjjoshi
 */
public class P11_mcm {
    
    public static int matrixChainOrder(int[] p) {

        int n = p.length;
        int[][] dp = new int[n][n];

        // cost is 0 when multiplying one matrix
        for (int i = 1; i < n; i++)
            dp[i][i] = 0;

        // chain length
        for (int len = 2; len < n; len++) {

            for (int i = 1; i < n - len + 1; i++) {

                int j = i + len - 1;
                dp[i][j] = Integer.MAX_VALUE;

                for (int k = i; k < j; k++) {

                    int cost = dp[i][k] + dp[k + 1][j]
                            + p[i - 1] * p[k] * p[j];

                    if (cost < dp[i][j]) {
                        dp[i][j] = cost;
                    }
                }
            }
        }

        return dp[1][n - 1];
    }


    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        
        // Example: matrices dimensions
        int[] p = {10, 20, 30, 40, 30};

        long startTime = System.nanoTime();

        int result = matrixChainOrder(p);

        long endTime = System.nanoTime();

        System.out.println("Minimum number of multiplications: " + result);

        long duration = endTime - startTime;

        System.out.println("Execution Time: " + duration + " nanoseconds");
        System.out.println("Execution Time: " + (duration / 1_000_000) + " milliseconds");
    }
    
}
