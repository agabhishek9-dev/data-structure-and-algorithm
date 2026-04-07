/**
 * LeetCode #242: Valid Anagram
 * Problem: Given two strings s and t, return true if t is an anagram of s.
 * Link: https://leetcode.com/problems/valid-anagram/
 *
 * SHORT PROBLEM STATEMENT:
 * "anagram" vs "nagaram" → true (same chars, same frequency)
 * "rat" vs "car" → false
 *
 * LOGIC: FREQUENCY COUNTING (HashMap)
 * 1. Count frequency of each char in both strings
 * 2. Compare frequency maps
 * 3. Same size + same counts = anagram
 *
 * Time: O(n) | Space: O(1) [26 letters only]
 */

import java.util.*;

public class Anagram {

    /**
     * Check if two strings are anagrams using HashMap
     *
     * CORE LOGIC:
     * 1. Build freq map for s1
     * 2. Build freq map for s2  
     * 3. Compare maps
     */
    public static boolean isAnagram(String s1, String s2) {
        // Quick length check
        if (s1.length() != s2.length())
            return false;

        // Frequency maps
        Map<Character, Integer> map1 = new HashMap<>();
        Map<Character, Integer> map2 = new HashMap<>();

        // Count frequencies in s1
        for (char c : s1.toCharArray()) {
            map1.put(c, map1.getOrDefault(c, 0) + 1);
        }

        // Count frequencies in s2
        for (char c : s2.toCharArray()) {
            map2.put(c, map2.getOrDefault(c, 0) + 1);
        }

        // Compare maps
        boolean anagram = true;
        if (map1.size() != map2.size()) {
            anagram = false;
        } else {
            for (Character c : map1.keySet()) {
                if (!map2.containsKey(c) || !map2.get(c).equals(map1.get(c))) {
                    anagram = false;
                    break;
                }
            }
        }

        return anagram;
    }

    public static void main(String[] args) {
        String s1 = "geeks";
        String s2 = "kseg";
        System.out.println(isAnagram(s1, s2));  // true
    }
}