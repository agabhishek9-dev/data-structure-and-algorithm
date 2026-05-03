package dsa.arraydemo;

import java.util.Arrays;

public class CopyDemo {
    public static void main(String[] args) {
        int[] original = {10, 20, 30};

        // --- 1. SHALLOW COPY ---
        // Both variables point to the exact same memory address.
        int[] shallowCopy = original;
        shallowCopy[0] = 99;

        System.out.println("--- After Shallow Copy Modification ---");
        System.out.println("Original: " + Arrays.toString(original));
        System.out.println("Shallow:  " + Arrays.toString(shallowCopy));
        // Result: Both change because they share the same "house".

        // Resetting original for the next demo
        original[0] = 10;

        // --- 2. DEEP COPY ---
        // Creates a brand new memory address with copied values.
        int[] deepCopy = original.clone();
        deepCopy[0] = 55;

        System.out.println("\n--- After Deep Copy Modification ---");
        System.out.println("Original: " + Arrays.toString(original));
        System.out.println("Deep:     " + Arrays.toString(deepCopy));
        // Result: Only the deepCopy changes; the original is safe.
    }
}

