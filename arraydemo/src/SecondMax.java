package dsa.arraydemo;

import java.util.Arrays;
import java.util.Comparator;

public class SecondMax {
    public static void main(String[] args) {
        int[] arr = {2,5,4,8,1,0};
        int max = Integer.MIN_VALUE;
        int maxIdx=-1;
        int sMax = Integer.MIN_VALUE;
        int sMaxIdx=-1;

        for(int i=0;i<arr.length;i++){
            if(arr[i]>max){
                max = arr[i];
                maxIdx = i;
            }
        }

        for(int i=0;i<arr.length;i++){
            if(arr[i]>sMax && i!=maxIdx){
                sMax=arr[i];
                sMaxIdx=i;
            }
        }

        System.out.println("First max is : "+max+" with index : "+maxIdx);
        System.out.println("First max is : "+sMax+" with index : "+sMaxIdx);

    }
}
