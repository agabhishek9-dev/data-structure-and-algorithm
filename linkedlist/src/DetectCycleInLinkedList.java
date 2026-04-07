/**
 * LeetCode #141: Linked List Cycle (Floyd's Cycle Detection)
 * Problem: Given head, determine if the linked list has a cycle.
 * Link: https://leetcode.com/problems/linked-list-cycle/
 *
 * SHORT PROBLEM STATEMENT:
 * Detect if linked list has a cycle/loop (node pointing back to previous node)
 * Return true if cycle exists, false otherwise
 *
 * LOGIC: FLOYD'S CYCLE DETECTION ALGORITHM (Tortoise & Hare)
 * - slow pointer: moves 1 step at a time (tortoise)
 * - fast pointer: moves 2 steps at a time (hare)  
 * - If they meet → cycle exists!
 * - If fast reaches end → no cycle
 *
 * WHY IT WORKS: In a cycle, fast will eventually lap slow
 * Time: O(n) | Space: O(1)
 */

import java.util.HashSet;

public class DetectCycleInLinkedList {

    // Node definition
    static class Node {
        int val;
        Node next;

        Node(int x) {
            val = x;
        }
    }

    /**
     * Detects cycle using Floyd's Tortoise & Hare algorithm
     *
     * CORE IDEA:
     * slow = 1 step, fast = 2 steps
     * If cycle → fast catches slow inside cycle
     * If no cycle → fast reaches null
     */
    static boolean hasCycle(Node head) {
        // Empty list or single node → no cycle
        if (head == null || head.next == null)
            return false;

        Node slow = head;    // Moves 1 step
        Node fast = head;    // Moves 2 steps

        // Continue until fast reaches end OR they meet
        while (fast != null && fast.next != null) {
            slow = slow.next;           // Tortoise: 1 step
            fast = fast.next.next;      // Hare: 2 steps

            // They met → CYCLE FOUND!
            if (slow == fast)
                return true;
        }

        // Fast reached end → NO CYCLE
        return false;
    }
}

/*
TURTLE vs RABBIT 🐢🐇
        - slow: 1 step    → slow = slow.next
- fast: 2 steps   → fast = fast.next.next
- slow == fast    → CYCLE! ✅
        - fast == null    → NO CYCLE ❌

VISUAL:
No cycle:   1→2→3→4→5→null    fast reaches null first
Cycle:      1→2→3→4↻back to 2  fast laps slow at some point*/
