package recursion;

public class BinarySearch {
   public static void main(String[] args) {
        int arr[]={1,2,3,4,5};
        int target = 2;

        int res = findElement(arr,0, (arr.length)-1, target);

        if (res == -1) {
            System.out.println("Not found..");
        } else {
             System.out.println("Found at position : " + res);
        }
    }

    public static int findElement(int arr[], int start, int end, int target){
        
        if(start>end) return -1;
        int mid=(start+end)/2;
      
        if(arr[mid]==target) return mid;            

        if(target<arr[mid]){
            return findElement(arr, start, (mid)-1, target);
        }
        else if (target>arr[mid]) {
            return findElement(arr, (mid)+1, end, target);
        }
        else
            return -1;
    }
   }
   
//  Ref : https://www.youtube.com/watch?v=hJmHJSyGAaI
// Q. Find first occurance of element in Array.
// Q. Reverse Array using Recursion.