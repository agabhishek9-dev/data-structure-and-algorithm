package dynamicProgramming;

public class Fibonacci {
    public static void main(String[] args) {
        int a = 35;
        int arr[] = new int[a+1];
        System.out.println("----"+fib(a,arr));
    }

    public static int fib(int n, int arr[]){
        if(n==0 || n==1) {
            return n;
        }
        if(!(arr[n]==0)) return arr[n];
        int ans = fib(n-2, arr) + fib(n-1, arr);
        arr[n]=ans;
        return ans;
    }
}
