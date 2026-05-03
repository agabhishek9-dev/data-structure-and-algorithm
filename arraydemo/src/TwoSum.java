package dsa.arraydemo;

import java.util.HashMap;
import java.util.Map;

public class TwoSum {
    public static void main(String[] args) {
        int[] arr = {3,6,1,8,4};
        int target = 12;

/*        for(int i=0;i<arr.length;i++){
            for(int j=i+1;j<arr.length;j++){
                if(arr[i]+arr[j]==target){
                    System.out.println("Found : "+i+" and "+j);
                    return;
                }

            }
        }
        System.out.println("No pair found");*/

        Map<Integer, Integer> map = new HashMap<>();

        for(int i=0;i<arr.length;i++){

            int complement = target-arr[i];

            if(map.containsKey(complement)) {
                System.out.println("Found");
                return;
            }
            map.put(arr[i], i);
        }


    }
}
