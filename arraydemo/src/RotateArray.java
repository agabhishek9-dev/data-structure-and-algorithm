package dsa.arraydemo;

import java.util.logging.Level;

public class RotateArray {
    public static void main(String[] args) {
        int[] arr = {5, 3, 8, 1, 4, 0, 2};
        int k = 2;

        k=k%arr.length;

        reverse(arr, 0, k-1);
        reverse(arr, k, arr.length-1);
        reverse(arr, 0,arr.length-1);

        for(int i:arr){
            System.out.print(i+" ");
        }
    }

    static void reverse(int[] arr, int start, int end){
        while(start<end){
            int temp=arr[start];
            arr[start]=arr[end];
            arr[end]=temp;
            start++;
            end--;
        }
    }
}

