import java.util.*;

public class CommonElementsInTwoArrays {
    public static void main(String[] args) {
        int[] a = {3,4,2,2,4};
        int[] b = {3,2,2,7};
        List<Integer> res = new ArrayList<>();

        Arrays.sort(a);
        Arrays.sort(b);
        int i = 0;
        int j =0;

        while(i<a.length && j<b.length){
            if(a[i] == b[j]){
                res.add(a[i]);
                i++;
                j++;
            }
            else if (a[i]<b[j]){
                i++;
            }
            else if (a[i]>b[j]){
                j++;
            }
        }

        for(int num : res){
            System.out.print(num+ " ");
        }







    }
}
