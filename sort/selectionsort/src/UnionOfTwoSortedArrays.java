import java.util.ArrayList;
import java.util.List;

public class UnionOfTwoSortedArrays {
    public static void main(String[] args) {
        int[] a = {1,2,3,4,5};
        int[] b = {1,2,3,6,7};

        List<Integer> ans = new ArrayList<>();

        int i = 0;
        int j = 0;

        while(i<a.length || j<b.length){
            if(a[i] == b[j]){
                ans.add(a[i]);
                i++;
                j++;
            }
            else if (a[i]<b[j]){
                ans.add(a[i]);
                i++;
            }
            else if (a[i]>b[j]){
                ans.add(b[j]);
                j++;
            }
        }

        System.out.println(ans);
    }
}
// INCOMPLETE