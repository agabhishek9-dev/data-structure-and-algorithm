/**
 * DISTINCT ELEMENTS: Count unique elements in array
 * Input: [1,2,3,2,4,1,5] → 5 unique
 */
import java.util.HashSet;
import java.util.Set;

public class DistinctElements {
    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 2, 4, 1, 5};

        Set<Integer> set = new HashSet<>();
        for (int i : arr) {
            set.add(i);
        }

        System.out.println(set.size());  // 5
    }
}