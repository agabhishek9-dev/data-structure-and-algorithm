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
