import java.sql.SQLOutput;
import java.util.Arrays;

public class FindPairWithGivenSum {
    public static void main(String[] args) {
        int[] arr = {4,9,1,6,2,8,3,7};
        int target = 13;
        boolean found = false;
        int n = arr.length;
        int low = 0;
        int high = n-1;

        Arrays.sort(arr);

        while(low<high){
            if(arr[low]+arr[high]>target) high--;
            else if(arr[low]+arr[high]<target) low++;
            else{
                found = true;
                break;
            }
        }
        if(found){
            System.out.println("Found : "+arr[low]+ " and " + arr[high]);
        }else System.out.println("Not found");

    }
}
