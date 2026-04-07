

import java.util.Arrays;

public class ClimbingStairs_Memoization {

    /**
     * Main entry point: Initializes DP array with -1 (uncomputed states)
     * and kicks off the recursive computation with memoization.
     */
    static int countStairs(int n){
        // DP array of size n+1 to store results for subproblems (0 to n steps)
        int[] dp = new int[n+1];
        Arrays.fill(dp, -1);  // -1 means "not computed yet"
        return getCount(n, dp);
    }

    /**
     * Recursive function with memoization:
     * - Base cases: 1 step = 1 way, 2 steps = 2 ways (1+1 or 2)
     * - Check if already computed (memoization hit) → return cached result
     * - Otherwise compute, store in DP, and return (memoization store)
     */
    static int getCount(int n, int[] dp){
        // BASE CASES
        if(n == 1) return 1;  // Only 1 way: [1]
        if(n == 2) return 2;  // 2 ways: [1,1] or [2]
        
        // MEMOIZATION CHECK: If already computed, return cached result
        if(dp[n] != -1) return dp[n];
        
        // RECURSIVE COMPUTATION: Ways to reach nth step = 
        // (ways to reach (n-1)th + ways to reach (n-2)th)
        int temp = getCount(n-1, dp) + getCount(n-2, dp);
        
        // STORE RESULT in DP array for future use (avoid recomputation)
        dp[n] = temp;
        return dp[n];
    }

    public static void main(String[] args) {
        int n = 5;
        int res = countStairs(n);
        System.out.println("Ways to climb " + n + " stairs: " + res);  // Output: 8
    }
}
