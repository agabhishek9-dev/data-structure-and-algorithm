class Node{
    int val;
    Node next;
    Node(int val){
        this.val = val;
    }
}

public class LinkedListImplementationOfQueue {

        Node head;
        Node tail;
        int size;

        void add(int val){
            Node temp = new Node(val);
            if(head==null){
                head=tail=temp;
            }else{
                tail.next = temp;
                tail = temp;
            }
            size++;
        }

        int remove(){
            if(size==0){
                System.out.println("Queue is empty");
                return -1;
            }
            int val = head.val;
            head = head.next;
            size--;
            return val;
        }

        int peek(){
            if(size==0){
                System.out.println("Queue is empty");
                return -1;
            }
            return head.val;
        }

        void display(){
            Node temp = head;
            while(temp != null){
                System.out.print(temp.val+" ");
                temp = temp.next;
            }
        }

    public static void main(String[] args) {

        LinkedListImplementationOfQueue q = new LinkedListImplementationOfQueue();
        int val = 10;
        q.add(10); q.add(20); q.add(30); q.add(40); q.add(50);
        q.display();
        System.out.println();
        q.add(60);
        System.out.println();
        q.display();
        System.out.println();
        q.remove();
        System.out.println();
        q.display();
        System.out.println();

        System.out.println(q.peek());
        q.display();
    }

}
