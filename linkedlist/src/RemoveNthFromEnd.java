/**
 * LeetCode #19: Remove Nth Node From End of List
 * Problem: Given head of linked list and integer n, remove nth node from end.
 * Link: https://leetcode.com/problems/remove-nth-node-from-end-of-list/
 *
 * SHORT PROBLEM STATEMENT:
 * Remove nth node counting from END of linked list (1-indexed)
 * Return head of modified list
 *
 * TWO POINTER MAGIC (Perfect Gap Technique):
 * 1. slow starts at head
 * 2. fast starts n+1 steps ahead  
 * 3. Move both until fast reaches end
 * 4. slow will be right before node to delete!
 *
 * Time: O(n) | Space: O(1)
 */

public class RemoveNthFromEnd {

    static class ListNode {
        int val;
        ListNode next;

        ListNode(int x) {
            val = x;
        }
    }

    /**
     * Remove nth node from END using TWO POINTERS
     *
     * CORE LOGIC:
     * Create perfect gap of n+1 between slow & fast
     * When fast ends → slow points to node BEFORE target
     */
    ListNode removeNthFromEnd(ListNode head, int n) {
        // Dummy node simplifies edge case (delete head)
        ListNode dummy = new ListNode(0);
        dummy.next = head;

        ListNode slow = dummy;   // Points to node BEFORE target
        ListNode fast = dummy;   // Leads by n+1 steps

        // Move fast n+1 steps ahead
        for (int i = 0; i <= n; i++) {
            fast = fast.next;
        }

        // Move both until fast reaches end
        while (fast != null) {
            slow = slow.next;
            fast = fast.next;
        }

        // Delete target node (nth from end)
        slow.next = slow.next.next;

        return dummy.next;  // Skip dummy
    }
}

/*
PERFECT GAP METHOD 🧮
1. dummy → head
2. fast moves n+1 ahead
3. slow & fast move together
4. slow.next = slow.next.next  → DELETE!

VISUAL (n=2, list:1→2→3→4→5):
dummy→1→2→3→4→5
slow     fast
     ↑         ↑ (fast at end)
slow.next = 4  → 1→2→3→5 ✅*/
