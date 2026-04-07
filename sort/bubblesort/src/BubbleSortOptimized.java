import java.util.Arrays;

public class BubbleSortOptimized {
    public static void main(String[] args) {
        int[] arr = {5,3,9,0,-1,2,1,-4};
        int len = arr.length;

        for(int i=0;i<len-1;i++){
            boolean isSorted = true;
            for(int j=0;j<len-1;j++){
                if(arr[j]>arr[j+1]){
                    isSorted = false;
                    break;
                }
            }
            if(isSorted) break;
            for(int j=0;j<len-1-i;j++){
                if(arr[j]>arr[j+1]){
                    int temp = arr[j];
                    arr[j] = arr[j+1];
                    arr[j+1] = temp;
                }
            }
        }
        for(int i : arr){
            System.out.print(i);
        }

    }
}
