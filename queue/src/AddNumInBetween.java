import java.util.LinkedList;
import java.util.Queue;

public class AddNumInBetween {

    /**
     * Problem:
     * Insert a given number at a specific index in a queue
     * while preserving the relative order of the other elements.
     *
     * LeetCode:
     * No exact standard LeetCode problem match for this same wording.
     * This is mainly a queue manipulation practice problem.
     *
     * Logic:
     * 1. Rotate the first 'idx' elements to the back of the queue.
     * 2. Add the new number.
     * 3. Rotate the remaining original elements back behind it.
     *
     * Example:
     * Queue = [10, 20, 30, 40, 50], num = 60, idx = 3
     * Result = [10, 20, 30, 60, 40, 50]
     */
    public static void main(String[] args) {
        Queue<Integer> q = new LinkedList<>();

        // Build the original queue
        q.add(10);
        q.add(20);
        q.add(30);
        q.add(40);
        q.add(50);

        // Print original queue without destroying its order
        // We rotate each element once and push it back
        for (int i = 0; i < q.size(); i++) {
            System.out.print(q.peek() + " ");
            q.add(q.remove());
        }
        System.out.println();

        int size = q.size(); // Original queue size before insertion
        int num = 60;        // Number to insert
        int idx = 3;         // Insert at index 3 (0-based index)

        // Move first 'idx' elements to the rear
        // This makes the target insertion position come to the front
        for (int i = 0; i < idx; i++) {
            q.add(q.remove());
        }

        // Insert the new element at the desired position
        q.add(num);

        // Move the remaining original elements behind the inserted number
        // Remaining count = original size - idx
        for (int i = 0; i < size - idx; i++) {
            q.add(q.remove());
        }

        // Print final queue
        while (!q.isEmpty()) {
            System.out.print(q.peek() + " ");
            q.remove();
        }
    }
}