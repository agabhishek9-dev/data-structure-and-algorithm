/**
 * PAIRS WITH DIFF K: Count pairs where |arr[i]-arr[j]| = k
 * Input: [2,4,1,4], k=2 → 2 pairs (4-2, 4-2)
 */
import java.util.HashSet;
import java.util.Set;

public class PairsWithDifferenceK {
    public static void main(String[] args) {
        int[] arr = {2, 4, 1, 4};
        int k = 2;

        Set<Integer> set = new HashSet<>();
        int count = 0;

        // Check for both num+k and num-k
        for (int num : arr) {
            // Check if pair exists with difference +k
            if (set.contains(num + k)) {
                count++;
            }
            // Check if pair exists with difference -k  
            if (set.contains(num - k)) {
                count++;
            }
            set.add(num);
        }

        System.out.println("Number of pairs with difference " + k + ": " + count);
    }
}