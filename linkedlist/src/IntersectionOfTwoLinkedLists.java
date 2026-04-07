/**
 * LeetCode #160: Intersection of Two Linked Lists
 * Problem: Given heads of two linked lists that may intersect at some node,
 * find the intersection node (or return null if no intersection).
 * Link: https://leetcode.com/problems/intersection-of-two-linked-lists/
 *
 * SHORT PROBLEM STATEMENT:
 * Two lists may merge at some point and share common tail.
 * Find first common node, or null if no intersection exists.
 *
 * BRILLIANT 2-Pointer Technique (Math Magic):
 * 1. Let p1 traverse list1, p2 traverse list2
 * 2. When p1 reaches end → redirect to list2 head
 * 3. When p2 reaches end → redirect to list1 head  
 * 4. They will meet at intersection (or both null)
 *
 * WHY IT WORKS: Makes both pointers travel same total distance
 * Time: O(n + m) | Space: O(1)
 */

import java.util.HashSet;

public class IntersectionOfTwoLinkedLists {

    // Node definition
    static class ListNode {
        int val;
        ListNode next;

        ListNode(int x) {
            val = x;
        }
    }

    /**
     * Finds intersection using TWO POINTERS technique
     *
     * CORE LOGIC:
     * p1 travels list1 → list2
     * p2 travels list2 → list1  
     * They meet at intersection!
     */
    public ListNode getIntersectionNode(ListNode headA, ListNode headB) {
        // Handle empty lists
        if (headA == null || headB == null) return null;

        ListNode p1 = headA;  // Pointer for list A
        ListNode p2 = headB;  // Pointer for list B

        // Run until both pointers meet OR reach null
        while (p1 != p2) {
            // p1 reaches end → jump to list B
            p1 = (p1 == null) ? headB : p1.next;

            // p2 reaches end → jump to list A  
            p2 = (p2 == null) ? headA : p2.next;
        }

        // Meeting point is intersection (or null)
        return p1;  // or p2, same result
    }
}

/*
TWO POINTER CROSSOVER 🧭✨
        1. p1: A→B     p2: B→A
2. Same total distance → meet at intersection
3. Both null → no intersection

VISUAL:
List A: 1→2→3→4→7→8→9
List B: 5→6     →7→8→9
        ^p1,p2 meet here!*/
