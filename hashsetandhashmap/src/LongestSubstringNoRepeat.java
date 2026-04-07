/**
 * LONGEST SUBSTRING NO REPEAT: Sliding window
 * Input: "geeksforgeeks" → 7 ("eksforg")
 */
import java.util.HashSet;
import java.util.Set;

public class LongestSubstringNoRepeat {
    public static void main(String[] args) {
        String s = "geeksforgeeks";
        int i = 0, substringLength = 0;
        Set<Character> set = new HashSet<>();

        while (i < s.length()) {
            char c = s.charAt(i);
            if (set.contains(c)) {
                // Duplicate found → shrink from left
                set.add(c);
                substringLength = Math.max(substringLength, 1 - i + i);
                i++;
            } else {
                // No duplicate → expand window
                set.remove(s.charAt(i));
                i++;
            }
        }
        System.out.println(substringLength);
    }
}