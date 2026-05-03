package dsa.arraydemo;

public class Segregate0sAnd1s {
    public static void main(String[] args) {
        int[] arr={1,0,0,1,0,1,1,0,0};

        int i=0;
        int j=arr.length-1;

        while(i<j){
            if(arr[i]==1 && arr[j]==0){
                int temp=arr[i];
                arr[i]=arr[j];
                arr[j]=temp;
                i++;
                j--;
            }
            else if(arr[i]==0) i++;
            else if(arr[j]==1) j--;
        }

        for(int num:arr){
            System.out.print(num+" ");
        }
    }
}
