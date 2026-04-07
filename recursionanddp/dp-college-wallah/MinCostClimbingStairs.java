public class MinCostClimbingStairs {

    static int minCost(int[] cost, int n){

        if(n==1 || n== 0) return cost[n];

        return cost[n]+Math.min(minCost(cost, n-1), minCost(cost, n-2));
    }
    public static void main (String[] args) {
        int[] cost = {1,5,9,4,7,0,6, 3};
        int ans = Math.min(minCost(cost, cost.length-1), minCost(cost, cost.length-2));
        System.out.println(ans);
    }
}
