import java.awt.*;
import java.util.LinkedList;
import java.util.Queue;

public class FirstNegativeNumberInEveryWindowOfKSize {
    public static void main(String[] args) {
        int[] arr = {12,-1,-7,8,-15,30,16,28};
        int window = 3;
        int k = 0;
        int tempNegative = 0;
        Queue<Integer> q = new LinkedList<>();

        while(k<=5){
            for(int i=k;i<k+window;i++){
                if(arr[i]<0){
                    tempNegative = arr[i];
                    break;
                }
            }
            q.add(tempNegative);
            k++;
        }


        while(!q.isEmpty()){
            System.out.print(q.remove()+ " ");
        }
    }
}

// INCOMPLETE : https://www.youtube.com/watch?v=Wx02SYibTQ8&list=PLqM7alHXFySGwOTADxwHrgH8m_XpgrB-k&index=20
