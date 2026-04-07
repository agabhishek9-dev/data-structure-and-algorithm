/**
 * TWO SUM: Check if pair exists that sums to target
 * Input: [2,7,11,15], target=9 → true (2+7)
 */
import java.util.HashSet;
import java.util.Set;

public class TwoSum {
    public static void main(String[] args) {
        int[] arr = {2, 7, 11, 15, 9, 2};
        int target = 9;

        Set<Integer> seen = new HashSet<>();
        boolean found = false;

        // ONE PASS: For each num, check if complement exists
        for (int num : arr) {
            int complement = target - num;  // What we need

            // If complement already seen → pair found!
            if (seen.contains(complement)) {
                found = true;
                break;
            }
            seen.add(num);  // Add current to seen
        }

        if (found) {
            System.out.println("present");
        } else {
            System.out.println("not present");
        }
    }
}