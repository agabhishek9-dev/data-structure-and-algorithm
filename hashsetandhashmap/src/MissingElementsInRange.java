/**
 * MISSING IN RANGE: Find numbers in [low,high] missing from array
 * Input: arr=[1,4,11,51,15], low=50, high=55 → [52,53,54,55]
 * LOGIC: Put array elements in HashSet → check range → missing = !contains()
 */
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class MissingElementsInRange {
    public static void main(String[] args) {
        int[] arr = {1, 4, 11, 51, 15};
        int low = 50;
        int high = 55;

        Set<Integer> set = new HashSet<>();
        // Step 1: Add all array elements to set (O(n))
        for (int i : arr) {
            set.add(i);
        }

        List<Integer> list = new ArrayList<>();
        // Step 2: Check each number in range [low,high]
        for (int i = low; i <= high; i++) {
            if (!set.contains(i)) {  // Missing!
                list.add(i);
            }
        }

        System.out.println(list);  // [52, 53, 54, 55]
    }
}