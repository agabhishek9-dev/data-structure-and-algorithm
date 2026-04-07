package recursion;

public class RecursionOnArrays {

    static int idx=0;
    static void printNums(int[] arr){

        if(idx==arr.length) return;
        System.out.print(arr[idx]+ " ");
        idx+=1;
        printNums(arr);

    }

    public static void main(String[] args) {
        int[] arr = {5,3,7,12,76,9,34,5};
        printNums(arr);
    }
}
