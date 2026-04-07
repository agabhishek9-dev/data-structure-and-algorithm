import java.util.Arrays;

public class FibonacciNumbers {

    static int[] arr;

    static int fib(int n){
        if(n<=1) return n;
        if(arr[n]!=-1) return arr[n];
        int ans = fib(n-1)+fib(n-2);
        arr[n]=ans;
        return ans;
    }
    public static void main(String[] args) {

        arr = new int[11];
        Arrays.fill(arr, -1);
        arr[0]=0;
        arr[1]=1;
        System.out.println(fib(10));
    }
}
