public class MovingAllZeroToEnd {
    public static void main(String[] args) {
        int[] arr = {5, 0, 9, 0, -1, 2, 1, -4};
        int len = arr.length;

        for(int i=0;i<len-1;i++){
            for(int j=0;j<len-1-i;j++){
                if(arr[j] == 0){
                    int temp = arr[j];
                    arr[j] = arr[j+1];
                    arr[j+1] = temp;
                }
            }
        }

        for(int i : arr){
            System.out.print(i + " ");
        }
    }
}

// read again two pointer method
// https://www.youtube.com/watch?v=Aa5gV3o7Rno&list=PLqM7alHXFySGwOTADxwHrgH8m_XpgrB-k&index=8


/*
public static void main(String[] args) {
    int[] arr = {0,5,-2,0,6,2,0,-5,1};

    int i=0;
    int j=0;

    while(i<arr.length){                // starting : if both indexes have non-zero, just move both pointers ahead
        if(arr[i]!=0 && arr[j]!=0){
            i++;
            j++;
        }
        else if(arr[i] ==0 && arr[j]==0){   // If both pointers have zero, just move any one ahead and another pointer anchor at zero
            i++;
        }
        else if(arr[i]!=0 && arr[j]==0){    // If one is zero and other non zero, swap. increase both pointers by one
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

}*/
