import java.util.LinkedList;
import java.util.Queue;

public class RearrangeQueueInterleaving {

    /**
     * Problem: Rearrange Queue in Interleaving Pattern
     *
     * Given: [1,2,3,4,5,6,7,8]
     * Wanted: [1,5,2,6,3,7,4,8]
     * Pattern: A1,B1,A2,B2,A3,B3,A4,B4
     *
     * Where A = first half, B = second half of original queue
     *
     * Logic (2 queues approach):
     * 1. Split queue into 2 halves using helper queue
     *    Original: [1,2,3,4 | 5,6,7,8]
     *    Helper:   [1,2,3,4]  Main: [5,6,7,8]
     *
     * 2. Interleave: Take 1 from helper, 1 from main, repeat
     *    Helper → Main: 1, then Main front 5 → [1,5,...]
     *    Helper → Main: 2, then Main front 6 → [1,5,2,6,...]
     *
     * Time: O(n), Space: O(n/2)
     */
    public static void main(String[] args) {
        Queue<Integer> q = new LinkedList<>();

        // Original queue: [1,2,3,4,5,6,7,8]
        q.add(1); q.add(2); q.add(3); q.add(4);
        q.add(5); q.add(6); q.add(7); q.add(8);

        Queue<Integer> helperQ = new LinkedList<>();
        int half = q.size() / 2;  // half = 4

        // Step 1: Move first half to helper queue
        // After this: helperQ = [1,2,3,4], q = [5,6,7,8]
        for (int i = 0; i < half; i++) {
            helperQ.add(q.remove());
        }

        // Step 2: Interleave pattern - alternate from both queues
        // Pattern: helper→main, helper→main, ...
        while (!helperQ.isEmpty()) {
            // Take first half element and put it in main queue
            q.add(helperQ.remove());  // 1→[1,5,6,7,8]

            // Take main queue's front (second half) and rotate it to back
            // This creates the interleaving effect
            q.add(q.remove());        // 5→[1,6,7,8,5]
        }

        // Result: [1,5,2,6,3,7,4,8] ✅ Perfect interleaving!
    }
}