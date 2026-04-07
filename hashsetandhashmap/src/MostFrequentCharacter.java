/**
 * MOST FREQUENT CHAR: Find character with highest frequency
 * Input: "aabbccddaa" → 'a' appears 4 times
 */
import java.util.HashMap;
import java.util.Map;

public class MostFrequentCharacter {
    public static void main(String[] args) {
        String s = "testsample";

        if (s == null || s.isEmpty()) {
            System.out.println("Input string is empty");
            return;
        }

        // Step 1: Count frequency of each character
        Map<Character, Integer> map = new HashMap<>();
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            map.put(c, map.getOrDefault(c, 0) + 1);
        }

        System.out.println(map);  // {t=3, e=2, s=2, a=1, m=1, p=1, l=1}

        // Step 2: Find max frequency character
        Character maxChar = null;
        int maxFreq = 0;

        for (Map.Entry<Character, Integer> entry : map.entrySet()) {
            if (entry.getValue() > maxFreq) {
                maxFreq = entry.getValue();
                maxChar = entry.getKey();
            }
        }

        if (maxChar != null) {
            System.out.println("Most frequent character: " + maxChar +
                    ", frequency: " + maxFreq);
        }
    }
}