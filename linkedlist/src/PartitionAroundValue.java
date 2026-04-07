/**
 * Cracking the Coding Interview: Partition List Around Value
 * Problem: Partition linked list around value k such that all nodes < k come before
 * all nodes >= k, while maintaining relative order within each partition.
 * Link: https://leetcode.com/problems/partition-list/ (LeetCode #86 equivalent)
 *
 * SHORT PROBLEM STATEMENT:
 * Input: 1→4→3→2→5→2, k=3
 * Output: 1→2→2→4→3→5  (all <3 before all >=3)
 *
 * TWO DUMMY NODES STRATEGY (Beautiful Solution):
 * 1. d1 → all nodes < k
 * 2. d2 → all nodes >= k
 * 3. Traverse once → partition into two lists
 * 4. Connect: smaller → larger → done!
 *
 * Time: O(n) | Space: O(1)
 */

public class PartitionAroundValue {

    static class Node {
        int val;
        Node next;
        Node(int val) { this.val = val; }
    }

    /**
     * Partitions list around value k
     * All <k come before all >=k (maintains relative order)
     *
     * TWO LIST APPROACH:
     * leftList:  all nodes < k
     * rightList: all nodes >= k
     * → leftList → rightList
     */
    static Node partition(Node head, int k) {
        // Two dummy heads for two partitions
        Node leftDummy = new Node(-1);   // < k
        Node rightDummy = new Node(-1);  // >= k

        Node p1 = leftDummy;       // Tail of smaller values
        Node p2 = rightDummy;     // Tail of larger values
        Node p = head;

        // ONE PASS: Partition all nodes
        while (p != null) {
            if (p.val < k) {
                // Add to smaller partition
                p1.next = p;
                p1 = p;
            } else {
                // Add to larger partition
                p2.next = p;
                p2 = p;
            }
            p = p.next;
        }

        // Connect smaller → larger
        p1.next = rightDummy.next;

        // End of larger partition
        p2.next = null;

        // Return head of smaller partition
        return leftDummy.next;
    }
}

/*
TWO DUMMY STRATEGY 🎯
1. leftDummy → <k nodes
2. rightDummy → >=k nodes
3. leftTail.next = rightDummy.next
4. rightTail.next = null

VISUAL (1→4→3→2→5→2, k=3):
left:  1→2→2    right: 4→3→5
        ↓connect
1→2→2→4→3→5 ✅*/
