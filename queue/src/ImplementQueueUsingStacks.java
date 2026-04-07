import java.util.Stack;

public class ImplementQueueUsingStacks {

    /**
     * LeetCode 232 - Implement Queue using Stacks
     * Link: https://leetcode.com/problems/implement-queue-using-stacks/
     *
     * Problem (short):
     * Implement a queue using two stacks. Support push/add (enqueue) and pop/remove (dequeue).
     * Queue is FIFO, but Stack is LIFO, so we need to reverse order for dequeue.
     *
     * Logic:
     * - add(): Simple - just push to main stack (becomes reversed order)
     * - remove():
     *   1. Pop ALL elements from main stack to helper stack (reverses order back to FIFO)
     *   2. Pop front element from helper stack (this is actual queue front)
     *   3. Push remaining elements back to main stack (ready for next dequeue)
     *
     * Time: add() = O(1), remove() = O(n) amortized
     * Space: O(n)
     */
    private Stack<Integer> stk = new Stack<>(); // Main stack holding queue elements (reversed order)

    // Add to rear of queue - just push to stack
    public void add(int val) {
        stk.push(val);  // Stack grows toward "rear" of logical queue
    }

    // Remove from front of queue (FIFO)
    public void remove() {
        // Handle empty queue case
        if (stk.isEmpty()) {
            System.out.println("Queue is empty");
            return;
        }

        Stack<Integer> helperStk = new Stack<>();

        // Step 1: Move ALL elements to helper stack
        // Main stack: [50,40,30,20,10] <- top
        // Helper:     [10,20,30,40,50] <- top (now FIFO order)
        while (!stk.isEmpty()) {
            helperStk.push(stk.pop());
        }

        // Step 2: Remove actual front element (10)
        helperStk.pop();  // Remove 10 (logical queue front)

        // Step 3: Move remaining elements back to main stack
        // Helper: [20,30,40,50] -> Main: [50,40,30,20] <- top (ready for next dequeue)
        while (!helperStk.isEmpty()) {
            stk.push(helperStk.pop());
        }
    }

    public static void main(String[] args) {
        ImplementQueueUsingStacks q = new ImplementQueueUsingStacks();

        // Add elements: logical queue = [10,20,30,40,50]
        // But stack stores as: [50,40,30,20,10] <- top
        q.add(10);
        q.add(20);
        q.add(30);
        q.add(40);
        q.add(50);

        // Remove front (10), queue becomes [20,30,40,50]
        q.remove();
    }
}