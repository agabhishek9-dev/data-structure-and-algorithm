import java.util.LinkedList;
import java.util.Queue;
import java.util.Stack;

public class ReverseQueue {

    /**
     * Problem:
     * Reverse all elements of a queue using an auxiliary stack.
     *
     * LeetCode:
     * No exact canonical LeetCode problem for "reverse a queue" in this direct form.
     * This is a standard stack + queue practice problem.
     *
     * Logic:
     * 1. Remove all queue elements and push them into a stack.
     *    This reverses the order because stack is LIFO.
     * 2. Pop all elements from the stack and add them back into the queue.
     *    Now the queue becomes reversed.
     *
     * Example:
     * Queue = [10, 20, 30, 40]
     * Reversed = [40, 30, 20, 10]
     */
    public static void main(String[] args) {
        Queue<Integer> q = new LinkedList<>();

        // Create the original queue
        q.add(10);
        q.add(20);
        q.add(30);
        q.add(40);

        // Print original queue without changing final order
        // Each element is removed from front and added again to rear
        for (int i = 0; i < q.size(); i++) {
            System.out.print(q.peek() + " ");
            q.add(q.remove());
        }

        Stack<Integer> stk = new Stack<>();

        // Move all queue elements into stack
        // Queue: front -> rear
        // Stack will reverse the order automatically
        while (!q.isEmpty()) {
            stk.add(q.remove());
        }

        System.out.println();

        // Move elements back from stack to queue
        // Since stack pops last inserted element first,
        // the queue gets reversed order
        while (!stk.isEmpty()) {
            q.add(stk.pop());
        }

        // Print reversed queue
        while (!q.isEmpty()) {
            System.out.print(q.peek() + " ");
            q.remove();
        }
    }
}