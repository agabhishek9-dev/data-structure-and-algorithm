/**
 * LeetCode #148: Sort List
 * Problem: Sort a linked list in O(n log n) time using constant space complexity.
 * Link: https://leetcode.com/problems/sort-list/
 *
 * LOGIC OVERVIEW:
 * 1. Find middle of list using slow-fast pointer (divide & conquer)
 * 2. Recursively sort left & right halves
 * 3. Merge two sorted halves using merge function
 * Time: O(n log n) | Space: O(log n) [recursion stack]
 */

public class MergeSortForLinkedList {

    // Node class definition
    static class Node {
        int val;
        Node next;
        Node(int val) { this.val = val; }
    }

    /**
     * Main merge sort function - divides list into halves recursively
     * Base case: single node or empty list (already sorted)
     */
    static Node mergeSort(Node head) {
        // BASE CASE: Single node or empty list - already sorted
        if (head == null || head.next == null)
            return head;

        // STEP 1: Find middle using slow-fast pointers
        Node slow = head;           // Moves 1 step
        Node fast = head;           // Moves 2 steps

        // Slow reaches middle, fast reaches end
        while (fast.next != null && fast.next.next != null) {
            slow = slow.next;               // Slow moves 1 step
            fast = fast.next.next;          // Fast moves 2 steps
        }

        // STEP 2: Split list into two halves
        Node head2 = slow.next;         // Right half head
        slow.next = null;               // Break connection (left half ends here)

        // STEP 3: Recursively sort both halves
        Node leftSorted = mergeSort(head);      // Sort left half
        Node rightSorted = mergeSort(head2);    // Sort right half

        // STEP 4: Merge sorted halves
        return merge(leftSorted, rightSorted);
    }

    /**
     * Merges two SORTED linked lists into one sorted list
     * Uses dummy node to simplify edge cases
     */
    static Node merge(Node head1, Node head2) {
        Node i = head1;     // Pointer for first sorted list
        Node j = head2;     // Pointer for second sorted list

        // Dummy node to handle empty result case easily
        Node dummy = new Node(-1);
        Node k = dummy;     // Current tail of merged list

        // STEP 1: Merge while both lists have nodes
        while (i != null && j != null) {
            if (i.val < j.val) {
                // Take smaller node from list1
                k.next = i;
                i = i.next;     // Move pointer forward
            } else {
                // Take smaller node from list2
                k.next = j;
                j = j.next;     // Move pointer forward
            }
            k = k.next;         // Move tail forward
        }

        // STEP 2: Attach remaining nodes
        if (i == null) {
            // List1 exhausted, attach rest of list2
            k.next = j;
        } else {
            // List2 exhausted, attach rest of list1
            k.next = i;
        }

        // Return head of merged list (skip dummy)
        return dummy.next;
    }
}

/*
1. Slow-Fast → Middle finder (slow: 1x, fast: 2x speed)
2. slow.next = null → SPLIT list into 2 halves
3. Recursion → sort(left) + sort(right)
4. Merge → compare heads, pick smaller, advance pointer
5. Dummy node → handles empty list elegantly*/