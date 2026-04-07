public class SelectionSortBasic {
    public static void main(String[] args) {
        int[] arr = {7,1,9,2,6,5,0,4};
        int size = arr.length;

        for(int i=0;i<size-1;i++){
            int min = Integer.MAX_VALUE;
            int idx = -1;
            for(int j=i;j<size;j++){
                if(arr[j]<min){
                    min = arr[j];
                    idx = j;
                }
            }
            int temp = arr[i];
            arr[i] = arr[idx];
            arr[idx] = temp;
        }

        for(int i : arr){
            System.out.print(i+ " ");
        }
    }
}
