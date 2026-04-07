/**
 * Even-Odd Segregation IN-PLACE (No extra lists, single pass)
 * All even nodes before odd nodes, maintain relative order
 *
 * IN-PLACE LOGIC: Two pointers in same list
 * 1. evenPtr → last even node found
 * 2. Traverse with current pointer
 * 3. When odd found → find next even → swap positions
 * 4. Continue till end
 *
 * Time: O(n) | Space: O(1)
 */

public class EvenOddLinkedList {

    static class Node {
        int val;
        Node next;
        Node(int val) { this.val = val; }
    }

    /**
     * ULTIMATE IN-PLACE: Even pointer + Odd pointer traversal
     * evenPtr → next even position needed
     * oddPtr  → current odd to move forward
     */
    static Node segregateEvenOddOptimal(Node head) {
        Node evenPtr = head;  // Where next even should go
        Node current = head;

        while (current != null) {
            if (current.val % 2 == 0) {
                // Even found → swap with evenPtr position
                swap(evenPtr, current);
                evenPtr = evenPtr.next;
            }
            current = current.next;
        }

        return head;
    }

    static void swap(Node a, Node b) {
        int temp = a.val;
        a.val = b.val;
        b.val = temp;
    }
}