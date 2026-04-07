import java.util.Arrays;

public class ClimbingStairs {



    static int climbStairs(int n){
        if(n==1) return 1;
        if(n==2) return 2;

        int[] dp = new int[n+1];
        java.util.Arrays.fill(dp, -1);
        return count(n,dp);
    }

    static int count(int n, int[] dp){
        if(n<=2) return n;
        if(dp[n]!=-1) return dp[n];

        dp[n] = count(n-1, dp)+count(n-2, dp);
        return dp[n];
    }

    public static void main(String[] args) {
        int n= 5;
        int paths = climbStairs(n);
        System.out.println(paths);
    }
}

//  70. Climbing Stairs
//  https://leetcode.com/problems/climbing-stairs/?envType=problem-list-v2&envId=dynamic-programming

