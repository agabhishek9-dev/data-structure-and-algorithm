import java.util.LinkedList;
import java.util.Queue;
import java.util.Stack;

public class RearrangeQueueInterleavingUsingStack {

    /**
     * Problem: Rearrange Queue in Interleaving Pattern (Stack Version)
     *
     * Given: [1,2,3,4,5,6,7,8]
     * Wanted: [1,5,2,6,3,7,4,8]  (A1,B1,A2,B2,A3,B3,A4,B4)
     *
     * Logic (Stack version - 5 steps):
     * 1. Push first half to stack → reverses A group
     * 2. Pop stack back to queue → A group now reversed
     * 3. Rotate queue → B group moves to front
     * 4. Push first half (now B group) to stack → reverses B
     * 5. Interleave: stack.pop() + q.remove() repeatedly
     *
     * Time: O(n), Space: O(n/2)
     */
    public static void main(String[] args) {
        Queue<Integer> q = new LinkedList<>();

        // Original: [1,2,3,4,5,6,7,8]
        q.add(1); q.add(2); q.add(3); q.add(4);
        q.add(5); q.add(6); q.add(7); q.add(8);

        int n = q.size();

        // Validate: must be even size for perfect interleaving
        if (n % 2 != 0) {
            System.out.println("Queue size must be even");
            return;
        }

        Stack<Integer> stk = new Stack<>();

        // ===== STEP 1: Push first half to stack (reverse A) =====
        // q: [1,2,3,4,5,6,7,8] → stk.push(1,2,3,4)
        // Now: q=[5,6,7,8], stk=[4,3,2,1] <- top
        for (int i = 0; i < n / 2; i++) {
            stk.push(q.remove());
        }

        // ===== STEP 2: Pop stack back to queue (A reversed) =====
        // stk.pop() → q.add(): 1,2,3,4
        // Now: q=[1,2,3,4,5,6,7,8]
        while (!stk.isEmpty()) {
            q.add(stk.pop());
        }

        // ===== STEP 3: Rotate first half to back (B to front) =====
        // Move [1,2,3,4] to back → q becomes [5,6,7,8,1,2,3,4]
        for (int i = 0; i < n / 2; i++) {
            q.add(q.remove());
        }

        // ===== STEP 4: Push first half (B group) to stack =====
        // q: [5,6,7,8,1,2,3,4] → stk.push(5,6,7,8)
        // Now: q=[1,2,3,4], stk=[8,7,6,5] <- top (B reversed)
        for (int i = 0; i < n / 2; i++) {
            stk.push(q.remove());
        }

        // ===== STEP 5: Interleave pattern =====
        // Stack has reversed B: [8,7,6,5] (pops 8→5)
        // Queue has A: [1,2,3,4]
        // Alternate: stk.pop() + q.remove()
        while (!stk.isEmpty()) {
            q.add(stk.pop());   // B4=8, B3=7, B2=6, B1=5
            q.add(q.remove());  // A1=1, A2=2, A3=3, A4=4
        }

        // Final: [1,5,2,6,3,7,4,8] ✅ Perfect!
        System.out.println(q);
    }
}