package dynamicProgramming;

import java.util.Arrays;

// public class MinCostClimbingStairs {
//     static int dp[];
//     public static void main(String[] args) {
//         int arr[] = {1,2,10,1,1,5};
//         int n = arr.length;

//         System.out.println("-------"+Math.min(getMincost(arr,0), getMincost(arr,1)));
        
//     }

//     public static int getMincost(int arr[], int i){

//         if(i>=arr.length) return 0;

//         int option1 = getMincost(arr, i+1);
//         int option2 = getMincost(arr, i+2);

//         int ans = arr[i] + Math.min(option1, option2);
//         return ans;
//     }
// }

// --------------------------------------------------------------------
//  Tabulation method

class Solution {
    static int dp[];
    public int minCostClimbingStairs(int[] cost) {
        dp = new int[cost.length];
        int n = cost.length;

        dp[0]=cost[0];
        dp[1]=cost[1];

        for(int i=2;i<n;i++){
            dp[i]=cost[i]+Math.min(dp[i-2], dp[i-1]);
        }
        return Math.min(dp[n-1], dp[n-2]);
    }
}