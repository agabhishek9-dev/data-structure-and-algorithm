/**
 * LeetCode #24: Swap Nodes in Pairs
 * Problem: Swap every two adjacent nodes in linked list and return head.
 * Link: https://leetcode.com/problems/swap-nodes-in-pairs/
 *
 * SHORT PROBLEM STATEMENT:
 * 1→2→3→4 → 2→1→4→3
 * Swap every PAIR of adjacent nodes
 * Return head of modified list
 *
 * LOGIC: Iterative Pair Swapping
 * 1. Use dummy node for clean iteration
 * 2. For each pair: first↔second swap
 * 3. Connect prev → second → first → next pair
 *
 * Time: O(n) | Space: O(1)
 */

public class SwapNodesInPairs {

    static class ListNode {
        int val;
        ListNode next;

        ListNode(int x) {
            val = x;
        }
    }

    /**
     * Swap every TWO adjacent nodes
     *
     * PATTERN:
     * prev → first → second → next
     * ↓ swap
     * prev → second → first → next
     */
    static ListNode swapPairs(ListNode head) {
        // Dummy simplifies first pair handling
        ListNode dummy = new ListNode(0);
        dummy.next = head;
        ListNode prev = dummy;

        // Continue while we have pairs (2+ nodes left)
        while (head != null && head.next != null) {
            // Current pair: first → second
            ListNode first = head;
            ListNode second = head.next;

            // Swap: prev → second → first → rest
            prev.next = second;
            first.next = second.next;
            second.next = first;

            // Move prev to end of swapped pair
            prev = first;
            head = first.next;  // Next pair to process
        }

        return dummy.next;
    }
}

/*
PAIR SWAP ALGORITHM 🔄
1. dummy → first → second → rest
2. prev.next = second
3. first.next = second.next
4. second.next = first  ← SWAP!
5. prev = first (end of pair)
6. head = first.next (next pair)

VISUAL:
dummy→1→2→3→4
        ↓swap
     2→1→3→4
prev=1, next pair=3→4 ✅*/
