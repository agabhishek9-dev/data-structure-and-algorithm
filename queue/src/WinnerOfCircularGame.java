import java.util.LinkedList;
import java.util.Queue;

public class WinnerOfCircularGame {

    /**
     * LeetCode 1823 - Find the Winner of the Circular Game
     * Link: https://leetcode.com/problems/find-the-winner-of-the-circular-game/
     *
     * Problem (short):
     * There are n friends standing in a circle and counting from 1 to k.
     * The person who counts k gets eliminated.
     * Repeat this process until only one person remains.
     * Return the winner.
     *
     * Logic:
     * We use a queue to simulate circular movement.
     *
     * For each round:
     * 1. Move the first (k - 1) people from front to rear.
     *    This simulates circular counting.
     * 2. Remove the k-th person from the front.
     * 3. Continue until only one person is left.
     *
     * Example:
     * n = 5, k = 3
     * Players: [1, 2, 3, 4, 5]
     * Elimination order eventually leaves winner = 4
     */
    public static void main(String[] args) {
        int n = 5;
        int k = 3;

        Queue<Integer> q = new LinkedList<>();

        // Add players 1 to n into the queue
        // Queue represents the current circular order
        for (int i = 1; i <= n; i++) {
            q.add(i);
        }

        // Keep eliminating until only one player remains
        while (q.size() > 1) {

            // Move first (k - 1) players to the rear
            // This simulates counting around the circle
            for (int i = 0; i < k - 1; i++) {
                q.add(q.remove());
            }

            // The player at the front is the k-th counted player
            // Remove that player from the game
            q.remove();
        }

        // The last remaining player is the winner
        System.out.println(q.peek());
    }
}