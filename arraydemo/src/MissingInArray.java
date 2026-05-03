package dsa.arraydemo;

import java.util.HashMap;
import java.util.Map;

public class MissingInArray {
    public static void main(String[] args) {
        int[] arr = {4,6,1,2,5,7};
        int size = arr.length+1;
        int originalSum=((size)*(size+1))/2;
        int arrSum=0;

        for(int i=0;i<arr.length;i++){
            arrSum=arrSum+arr[i];
        }

        System.out.println("Missing number is : "+(originalSum-arrSum));



    }
}
