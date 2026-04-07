/**
 * Array Subset Problem
 * Problem: Check if array B is a subset of array A (all B elements present in A)
 * Link: Common interview question (not LeetCode numbered)
 *
 * SHORT PROBLEM STATEMENT:
 * A = [11, 1, 13, 21, 3, 7], B = [11, 3, 7, 1] → true
 * A = [11, 1, 13, 21, 3, 7], B = [11, 3, 7, 1, 23] → false
 *
 * LOGIC: FREQUENCY MAPPING
 * 1. Count frequency of ALL elements in A
 * 2. For each B element → check if A has enough count
 * 3. If any missing → false
 *
 * Time: O(n+m) | Space: O(n)
 */

import java.util.*;

public class ArraySubset {

    public static void main(String[] args) {
        int[] a = {11, 1, 13, 21, 3, 7};
        int[] b = {11, 3, 7, 1};

        System.out.println(isSubset(a, b));  // true
    }

    /**
     * Check if array B is subset of array A
     *
     * CORE LOGIC:
     * 1. Build freq map for A
     * 2. For each B element → decrement A's count
     * 3. All counts >= 0 → B is subset of A
     */
    public static boolean isSubset(int[] a, int[] b) {
        // Frequency map for A
        Map<Integer, Integer> freqA = new HashMap<>();

        // Count all elements in A
        for (int num : a) {
            freqA.put(num, freqA.getOrDefault(num, 0) + 1);
        }

        // Check each element in B
        for (int num : b) {
            if (freqA.getOrDefault(num, 0) == 0) {
                return false;  // B has element not in A
            }
            freqA.put(num, freqA.get(num) - 1);
        }

        return true;
    }
}