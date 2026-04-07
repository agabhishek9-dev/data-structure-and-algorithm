package recursion;

public class PowerOfNumber {
    public static void main(String[] args) {
         int n =2;
        int rev = getReverse(n);
    }

    //  123

    public static int getReverse(int n){
        int i=1;
        int a = n/10;
        return getReverse(n);
    }
   
}


//  - PENDING : GeeksForGeeks : https://www.youtube.com/watch?v=UTutbbpOLgE&list=LL&index=4&t=1144s
