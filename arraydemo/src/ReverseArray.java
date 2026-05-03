package dsa.arraydemo;

public class ReverseArray {
    public static void main(String[] args) {
        int[] arr = {5,3,1,8,6,0};

        int j=arr.length-1;

        for(int i=0;i<j;i++){
            int temp = arr[i];
            arr[i]=arr[j];
            arr[j]=temp;
            j--;
        }

        for(int i:arr){
            System.out.print(i+" ");
        }
    }
}


// Optimized code - another option using while

/*int i = 0;
int j = arr.length - 1;

while (i < j) {
    int temp = arr[i];
    arr[i] = arr[j];
    arr[j] = temp;
    i++;
    j--;
}*/
