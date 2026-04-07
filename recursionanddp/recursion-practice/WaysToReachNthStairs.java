package recursion;

public class WaysToReachNthStairs {
    public static void main(String[] args) {
        int n = 5;
        System.out.println("--- No. of ways are : "+countWays(n));
    }

    public static int countWays(int n){
        if(n<=2) return n;
        return countWays(n-1) + countWays(n-2);
    }
}
