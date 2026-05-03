package dsa.arraydemo;

import java.util.ArrayList;

public class MergeTwoSortedArrays {
    public static void main(String[] args) {
        int[] arr1 = {2,5,6,9};
        int[] arr2 = {1,3,4,5,10,11};

        int i=0;
        int j=0;

        ArrayList<Integer> ans = new ArrayList<>();

        while(i<arr1.length && j<arr2.length){
            if(arr1[i]<arr2[j]){
                ans.add(arr1[i]);
                i++;
            }
            else if(arr2[j]<arr1[i]){
                ans.add(arr2[j]);
                j++;
            }
            else if(arr2[j]==arr1[i]){
                ans.add(arr1[i]);
                ans.add(arr2[j]);
                i++;
                j++;
            }
        }

        while(i<arr1.length){
            ans.add(arr1[i]);
            i++;
        }

        while(j<arr2.length){
            ans.add(arr2[j]);
            j++;
        }


        System.out.println(ans);
    }
}
