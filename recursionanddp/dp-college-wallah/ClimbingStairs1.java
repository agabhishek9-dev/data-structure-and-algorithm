import java.util.Arrays;

public class ClimbingStairs1 {


    static int countStairs(int n){
        int[] dp = new int[n+1];
        Arrays.fill(dp,-1);
        return getCount(n, dp);
    }

    static int getCount(int n, int[] dp){
        if(n==1) return 1;
        if(n==2) return 2;

        if(dp[n]!=-1) return dp[n];
        int temp = getCount(n-1, dp)+getCount(n-2, dp);

        dp[n] = temp;
        return dp[n];
    }

    public static void main(String[] args) {
        int n= 5;
        int res = countStairs(n);

        System.out.println(res);
    }
}
