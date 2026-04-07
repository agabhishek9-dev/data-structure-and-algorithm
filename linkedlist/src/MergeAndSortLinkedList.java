/**
 * LeetCode #21: Merge Two Sorted Lists
 * Problem: Merge two sorted linked lists and return it as a sorted list.
 * Link: https://leetcode.com/problems/merge-two-sorted-lists/
 *
 * LOGIC OVERVIEW:
 * 1. Use dummy node to simplify edge cases
 * 2. Compare heads of both lists, pick smaller
 * 3. Attach smaller node to result, advance its pointer
 * 4. Repeat until one list is exhausted
 * 5. Attach remaining nodes from non-empty list
 * Time: O(n + m) | Space: O(1)
 */

public class MergeAndSortLinkedList {

    // Node class definition
    static class Node {
        int val;
        Node next;
        Node(int val) { this.val = val; }
    }

    /**
     * Merges TWO SORTED linked lists into one sorted list
     * @param head1 - head of first sorted list
     * @param head2 - head of second sorted list
     * @return head of merged sorted list
     */
    Node mergeAndSort(Node head1, Node head2) {
        Node i = head1;     // Pointer for list 1
        Node j = head2;     // Pointer for list 2

        // Dummy node makes edge cases (empty lists) easy
        Node dummy = new Node(-1);
        Node k = dummy;     // Tail pointer for result list

        // STEP 1: Compare and merge while BOTH lists have nodes
        while (i != null && j != null) {
            if (i.val <= j.val) {
                // List1's current node is smaller/equal
                k.next = i;     // Attach to result
                i = i.next;     // Advance list1 pointer
            } else {
                // List2's current node is smaller
                k.next = j;     // Attach to result
                j = j.next;     // Advance list2 pointer
            }
            k = k.next;         // Move result tail forward
        }

        // STEP 2: Attach remaining nodes from non-empty list
        if (i == null) {
            // List1 exhausted, attach rest of list2
            k.next = j;
        } else {
            // List2 exhausted, attach rest of list1
            k.next = i;
        }

        // Return actual head (skip dummy node)
        return dummy.next;
    }
}


/*1. 3 POINTERS: i(list1), j(list2), k(result tail)
2. DUMMY NODE → Simplifies empty list handling
3. WHILE both non-null → Compare i.val <= j.val
4. Pick smaller → k.next = smaller, advance THAT pointer
5. Remaining → Attach whichever list still has nodes*/

/*List1: 1→2→4
List2: 1→3→4
Merge:  1→1→2→3→4→4*/
