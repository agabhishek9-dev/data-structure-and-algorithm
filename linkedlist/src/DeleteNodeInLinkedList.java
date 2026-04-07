/**
 * LeetCode #237: Delete Node in a Linked List
 * Problem: Write a function to delete a node (except the tail) in a singly linked list, 
 * given only access to that node.
 * Link: https://leetcode.com/problems/delete-node-in-a-linked-list/
 *
 * SHORT PROBLEM STATEMENT:
 * - You are given the node to be deleted (not the head)
 * - You CANNOT access the previous node (singly linked list)
 * - Delete the TARGET node in O(1) time
 *
 * BRILLIANT TRICK (The Magic Copy-Paste):
 * Copy data from NEXT node into target, then skip the next node
 * 1->2->3->4, delete node 2:
 * Copy 3's data into 2: 1->3->3->4  
 * Delete next node: 1->3->4 ✓
 *
 * Time: O(1) | Space: O(1)
 */

public class DeleteNodeInLinkedList {

    // Node definition for singly linked list
    static class ListNode {
        int val;
        ListNode next;

        ListNode(int x) {
            val = x;
        }
    }

    /**
     * Deletes the TARGET node (when you don't have head/previous node access)
     *
     * MAGIC TRICK:
     * 1. Copy NEXT node's value into target
     * 2. Skip the next node (target.next = target.next.next)
     */
    static void deleteNode(ListNode target) {
        // Copy data from NEXT node into target node
        target.val = target.next.val;

        // Skip the next node (effectively delete it)
        target.next = target.next.next;
    }
}

/*
TRADITIONAL DELETE: prev.next = target.next  ❌ [Need previous node]
MAGIC COPY-PASTE:  target.val = next.val, target.next = next.next  ✅ [O(1)]

Before: 1 -> 2 -> 3 -> 4    (target = node 2)
Step 1: 1 -> [2=3] -> 3 -> 4
Step 2: 1 -> 3 -> 4         ✅*/
