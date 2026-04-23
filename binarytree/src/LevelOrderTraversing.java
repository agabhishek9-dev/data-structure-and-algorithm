import java.util.LinkedList;
import java.util.Queue;

public class LevelOrderTraversing { // BFS Traversing

    static Node generateTree() {
        Node a = new Node(3);
        Node b = new Node(4);
        Node c = new Node(2);
        Node d = new Node(-1);
        Node e = new Node(1);
        Node f = new Node(7);
        Node g = new Node(9);
        Node h = new Node(6);

        a.leftNode = b;  a.rightNode = c;
        b.leftNode = d;  b.rightNode = e;
        c.leftNode = f;  c.rightNode = g;
        e.leftNode = h;

/*               (3)
                /   \
              (4)   (2)
             /   \ /   \
           (-1) (1)(7) (9)
                /
              (6)
*/


        return a;
    }
    static void levelOrder(Node root){
        Queue<Node> q = new LinkedList<>();
        q.add(root);
        while(!q.isEmpty()){
            Node temp = q.remove();
            System.out.print(temp.val+" ");
            if(temp.leftNode!=null) q.add(temp.leftNode);
            if(temp.rightNode!=null) q.add(temp.rightNode);
        }
    }

    public static void main(String[] args) {
        Node root = generateTree();
        levelOrder(root);
    }
}
