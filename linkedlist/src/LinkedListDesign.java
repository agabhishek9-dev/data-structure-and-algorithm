/**
 * LeetCode #707: Design Linked List
 * Problem: Design your implementation of a linked list.
 * Link: https://leetcode.com/problems/design-linked-list/
 *
 * SHORT PROBLEM STATEMENT:
 * Build a linked list class and support common operations like:
 * - insert at beginning
 * - insert at end
 * - delete nodes
 * - get/search values
 * - display/traverse the list
 *
 * LOGIC OVERVIEW:
 * 1. Maintain head pointer -> start of the list
 * 2. Maintain tail pointer -> helps in O(1) insertion at end
 * 3. For insertion at front:
 *      newNode.next = head
 *      head = newNode
 * 4. For insertion at end:
 *      tail.next = newNode
 *      tail = newNode
 * 5. For deletion/search/traversal:
 *      move node by node using a temporary pointer
 *
 * WHY THESE METHODS ARE IMPORTANT FOR REVISION:
 * This gives you a complete basic singly linked list template,
 * which helps in interview revision before solving linked-list questions.
 *
 * Time Complexity Summary:
 * - addFirst()  -> O(1)
 * - addLast()   -> O(1) using tail
 * - display()   -> O(n)
 * - size()      -> O(n)
 * - search()    -> O(n)
 * - deleteFirst()-> O(1)
 * - deleteLast()-> O(n)
 */

public class LinkedListDesign {

    /**
     * Node class:
     * Each node stores:
     * - val  -> data
     * - next -> reference to next node
     */
    static class Node {
        int val;
        Node next;

        Node(int val) {
            this.val = val;
        }
    }

    /**
     * Custom singly linked list implementation
     */
    static class LinkedList {
        Node head;
        Node tail;

        LinkedList() {
            head = null;
            tail = null;
        }

        /**
         * Insert a node at the beginning of the list
         *
         * Example:
         * 10 -> 20
         * addFirst(5)
         * 5 -> 10 -> 20
         */
        void addFirst(int val) {
            Node node = new Node(val);

            // If list is empty, both head and tail will point to new node
            if (head == null) {
                head = tail = node;
                return;
            }

            // New node points to current head
            node.next = head;

            // Move head to new node
            head = node;
        }

        /**
         * Insert a node at the end of the list
         *
         * Using tail makes this O(1)
         */
        void addLast(int val) {
            Node node = new Node(val);

            // If list is empty, new node is both head and tail
            if (head == null) {
                head = tail = node;
                return;
            }

            // Current tail should point to new node
            tail.next = node;

            // Update tail to new last node
            tail = node;
        }

        /**
         * Delete first node of the list
         */
        void deleteFirst() {
            // Nothing to delete
            if (head == null) {
                System.out.println("List is empty.");
                return;
            }

            // If only one node exists
            if (head == tail) {
                head = tail = null;
                return;
            }

            // Move head one step ahead
            head = head.next;
        }

        /**
         * Delete last node of the list
         *
         * In singly linked list, we must reach the second last node first.
         */
        void deleteLast() {
            // Empty list
            if (head == null) {
                System.out.println("List is empty.");
                return;
            }

            // Only one node present
            if (head == tail) {
                head = tail = null;
                return;
            }

            Node temp = head;

            // Stop at second last node
            while (temp.next != tail) {
                temp = temp.next;
            }

            // Remove last node
            temp.next = null;

            // Update tail
            tail = temp;
        }

        /**
         * Search if a value exists in the list
         *
         * @return true if found, else false
         */
        boolean search(int key) {
            Node temp = head;

            // Traverse entire list
            while (temp != null) {
                if (temp.val == key) {
                    return true;
                }
                temp = temp.next;
            }

            return false;
        }

        /**
         * Return size of linked list
         */
        int size() {
            int count = 0;
            Node temp = head;

            // Count nodes one by one
            while (temp != null) {
                count++;
                temp = temp.next;
            }

            return count;
        }

        /**
         * Display the linked list without modifying head
         *
         * IMPORTANT:
         * Never move original head while printing,
         * otherwise list structure is lost.
         */
        void display() {
            Node temp = head;

            // Traverse using temp pointer
            while (temp != null) {
                System.out.print(temp.val + " -> ");
                temp = temp.next;
            }

            System.out.println("null");
        }

        /**
         * Check whether linked list is empty
         */
        boolean isEmpty() {
            return head == null;
        }

        /**
         * Return first element
         */
        int getFirst() {
            if (head == null) {
                System.out.println("List is empty.");
                return -1;
            }
            return head.val;
        }

        /**
         * Return last element
         */
        int getLast() {
            if (tail == null) {
                System.out.println("List is empty.");
                return -1;
            }
            return tail.val;
        }
    }

    public static void main(String[] args) {
        LinkedList ll = new LinkedList();

        ll.addFirst(10);
        ll.addFirst(20);
        ll.addLast(30);
        ll.addLast(40);

        System.out.println("Linked List:");
        ll.display();

        System.out.println("Size: " + ll.size());
        System.out.println("Is 30 present? " + ll.search(30));
        System.out.println("First element: " + ll.getFirst());
        System.out.println("Last element: " + ll.getLast());

        ll.deleteFirst();
        System.out.println("After deleteFirst():");
        ll.display();

        ll.deleteLast();
        System.out.println("After deleteLast():");
        ll.display();
    }
}