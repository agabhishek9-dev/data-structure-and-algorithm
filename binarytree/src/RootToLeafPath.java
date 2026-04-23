import java.util.ArrayList;

public class RootToLeafPath { // BFS Traversing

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
    static void printRootToLeafPaths(Node root, ArrayList<ArrayList<Integer>> allPaths, ArrayList<Integer> currentPath){

    if(root == null) return;

        currentPath.add(root.val);
        if(root.leftNode == null && root.rightNode == null){
            allPaths.add(new ArrayList<>(currentPath));
        }
        else{
            printRootToLeafPaths(root.leftNode, allPaths, currentPath);
            printRootToLeafPaths(root.rightNode, allPaths, currentPath);
        }


        currentPath.remove(currentPath.size() - 1);



    }

    public static void main(String[] args) {
        Node root = generateTree();
        ArrayList<ArrayList<Integer>> allPaths = new ArrayList<>();
        ArrayList<Integer> currentPath = new ArrayList<>();
        printRootToLeafPaths(root, allPaths, currentPath);
        System.out.println(allPaths);

    }
}
