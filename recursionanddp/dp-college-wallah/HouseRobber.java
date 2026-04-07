import java.util.ArrayList;

public class HouseRobber {

    static int getSum(int[] cost){
        int idx = cost.length-1;
        int[] dp = new int[cost.length];
        dp[0]=cost[0];
        return getRobbedSum(cost, idx, dp);
    }

    static int getRobbedSum(int[] cost, int idx, int[] dp){
        if(idx==0) return dp[0];
        if(idx<0) return cost[0];

        int skip = getRobbedSum(cost, idx-1, dp);
        int pick = cost[idx] + getRobbedSum(cost, idx-2, dp);

        dp[idx] = Math.max(skip, pick);

        return dp[idx];

    }

    public static void main(String[] args) {
        int[] cost = {1,2,3,1};

        int res = getSum(cost);
        System.out.println(res);
    }

}
