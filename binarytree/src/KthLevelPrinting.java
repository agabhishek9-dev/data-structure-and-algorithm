import java.util.LinkedList;
import java.util.Queue;

public class KthLevelPrinting { // BFS Traversing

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
    static void printKthLevel(Node root, int level, int targetLevel){
       if(root == null) return;

       if(level == targetLevel){
           System.out.print(root.val);
       }

       printKthLevel(root.leftNode,level+1, targetLevel);
       printKthLevel(root.rightNode,level+1, targetLevel);
    }

    public static void main(String[] args) {
        Node root = generateTree();
        int level = 1;
        int targetLevel = 3;
        printKthLevel(root, level, targetLevel);
    }
}
