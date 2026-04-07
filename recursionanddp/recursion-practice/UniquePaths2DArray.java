package recursion;

public class UniquePaths2DArray {

    static int getPaths(int m, int n){
        if(m==1 || n==1) return 1;
        return getPaths(m, n-1) + getPaths(m-1, n);
    }
    public static void main(String[] args) {
        int m=3;
        int n=4;
        System.out.println(getPaths(m,n));
    }
}
