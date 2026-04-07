package recursion;

public class Fibonacci {
    public static void main(String[] args) {
        int n = 35;
        System.out.println("Fibonacci at "+n+"th position is : "+getFibNumber(n));
    }

    public static int getFibNumber(int n){
        if(n==0 || n==1) return n;
        int temp = getFibNumber(n-2);
        return getFibNumber(n-1)+temp;
    }
}
//  Ref : https://www.youtube.com/watch?v=UTutbbpOLgE&list=LL&index=4&t=1144s

