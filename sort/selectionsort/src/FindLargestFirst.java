public class FindLargestFirst {
    public static void main(String[] args) {
        int[] arr = {4,9,2,0,1,6,9,3};
        int len = arr.length;

        for(int i=0;i<len-1;i++){
            int largest = Integer.MIN_VALUE;
            int idx = -1;
            for(int j=i; j<len;j++){
                if(arr[j]>largest){
                    largest = arr[j];
                    idx = j;
                }
            }
            int temp = arr[idx];
            arr[idx] = arr[i];
            arr[i] = temp;
        }
        for(int i : arr){
            System.out.print(i+ " ");
        }
    }
}
