public class ReverseLinkedList {

    static class Node {
        int val;
        Node next;

        Node(int x) {
            val = x;
        }
    }

    static Node reverseNodes(Node head){

        if(head.next==null) return head;

        Node temp = reverseNodes(head.next);
        temp.next = head;
        return temp;

    }
}
