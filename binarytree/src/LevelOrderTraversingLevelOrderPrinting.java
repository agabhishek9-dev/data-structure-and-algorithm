import java.util.LinkedList;
import java.util.Queue;

class Pair{
    Node node;
    int level;

    public Pair(Node node, int level) {
        this.node = node;
        this.level = level;
    }
}
public class LevelOrderTraversingLevelOrderPrinting { // BFS Traversing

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
    static void levelOrder(Pair rootPair){
        Queue<Pair> q = new LinkedList<>();
        q.add(rootPair);
        int currentLevel = rootPair.level;
        while(!q.isEmpty()){
            Pair temp = q.remove();
            if(temp.level!=currentLevel){
                currentLevel++;
                System.out.println();
            }

            System.out.print(temp.node.val+" ");

            if(temp.node.leftNode!=null) q.add(new Pair(temp.node.leftNode, (temp.level)+1));
            if(temp.node.rightNode!=null) q.add(new Pair(temp.node.rightNode, (temp.level)+1));

        }
    }

    public static void main(String[] args) {
        Node root = generateTree();
        int level = 1;
        Pair rootPair = new Pair(root, level);
        levelOrder(rootPair);
    }
}
