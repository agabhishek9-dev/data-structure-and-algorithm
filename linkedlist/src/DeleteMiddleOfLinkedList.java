/**
 * LeetCode #2095: Delete the Middle Node of a Linked List
 * Problem: Given the head of a linked list, delete the middle node and return the head.
 * Link: https://leetcode.com/problems/delete-the-middle-node-of-a-linked-list/
 *
 * SHORT PROBLEM STATEMENT:
 * - If the list has only one node, return null.
 * - Otherwise, delete the middle node of the linked list.
 * - For even length, the middle is the n/2-th node (0-based indexing idea in problem explanation).
 *
 * LOGIC OVERVIEW:
 * 1. Use slow and fast pointers to find the middle node.
 * 2. Keep track of the node just before the middle.
 * 3. Once middle is found, remove it by changing links:
 *      prev.next = slow.next;
 *
 * WHY THIS WORKS:
 * - slow moves 1 step at a time
 * - fast moves 2 steps at a time
 * - when fast reaches the end, slow will be at the middle
 *
 * Time Complexity: O(n)
 * Space Complexity: O(1)
 */

public class DeleteMiddleOfLinkedList {

    // Definition of a linked list node
    static class Node {
        int val;
        Node next;

        Node(int x) {
            val = x;
        }
    }

    /**
     * Deletes the middle node of the linked list
     * and returns the updated head.
     */
    Node deleteMid(Node head) {

        // Base case:
        // If list is empty OR has only one node,
        // then after deleting middle, list becomes empty
        if (head == null || head.next == null) return null;

        // slow -> will reach the middle node
        Node slow = head;

        // fast -> moves twice as fast as slow
        Node fast = head;

        // prev -> keeps track of node before middle
        Node prev = null;

        // Move slow by 1 step and fast by 2 steps
        // When loop ends, slow will point to middle node
        while (fast != null && fast.next != null) {
            prev = slow;             // store previous node of slow
            slow = slow.next;        // move slow by 1
            fast = fast.next.next;   // move fast by 2
        }

        // Remove middle node:
        // connect previous node directly to node after middle
        prev.next = slow.next;

        // Return updated list head
        return head;
    }
}


/*
Revision notes
Keep this in mind for quick revision:
slow finds middle.
fast helps slow reach middle.
prev is needed because in singly linked list we cannot move backward.
Delete middle by skipping it: prev.next = slow.next.*/
