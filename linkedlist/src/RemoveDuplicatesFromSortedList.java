/**
 * LeetCode #83: Remove Duplicates from Sorted List
 * Problem: Given sorted linked list, delete all duplicates so each element appears only once.
 * Link: https://leetcode.com/problems/remove-duplicates-from-sorted-list/
 *
 * SHORT PROBLEM STATEMENT:
 * Sorted list: 1→1→2→3→3
 * Remove duplicates: 1→2→3
 * Return head of modified list
 *
 * LOGIC: ONE PASS COMPARISON
 * Since list is SORTED:
 * 1. If current.val == next.val → duplicate, skip next
 * 2. Else → keep current
 * 3. current.next = current.next.next to skip duplicate
 *
 * Time: O(n) | Space: O(1)
 */

public class RemoveDuplicatesFromSortedList {

    static class ListNode {
        int val;
        ListNode next;

        ListNode(int x) {
            val = x;
        }
    }

    /**
     * Remove all duplicates from SORTED linked list
     *
     * KEY INSIGHT: Since sorted, duplicates are adjacent
     * Just compare current with NEXT node
     */
    public ListNode deleteDuplicates(ListNode head) {
        ListNode current = head;

        // Traverse till second last node
        while (current != null && current.next != null) {
            // If duplicate found
            if (current.val == current.next.val) {
                // Skip the duplicate
                current.next = current.next.next;
            } else {
                // Move to next unique element
                current = current.next;
            }
        }

        return head;
    }
}

/*
SORTED LIST DUPLICATE REMOVAL ✅
        while current & current.next exist:
        if current.val == current.next.val:
current.next = current.next.next  → SKIP!
        else:
current = current.next           → MOVE!

VISUAL:
        1→1→2→3→3
        ↑
current.next = 2  → 1→2→3→3
        ↑
current.next = 4  → 1→2→3   ✅*/
