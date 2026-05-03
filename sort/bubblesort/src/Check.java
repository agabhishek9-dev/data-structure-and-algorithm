public class Check {
    public static void main(String[] args) {
        int[] arr = {0,5,-2,0,6,2,0,-5,1};

        int i=0;
        int j=0;

       while(i<arr.length){
           if(arr[i]!=0 && arr[j]!=0){
               i++;
               j++;
           }
           else if(arr[i] ==0 && arr[j]==0){
               i++;
           }
           else if(arr[i]!=0 && arr[j]==0){
               int temp = arr[i];
               arr[i]=arr[j];
               arr[j]=temp;
               j++;
               i++;
           }
        }


        for(int num : arr){
            System.out.print(num+ " ");
        }

    }
}
